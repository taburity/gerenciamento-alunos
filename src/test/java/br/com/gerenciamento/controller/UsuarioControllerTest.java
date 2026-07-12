package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(UsuarioController.class)
class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceUsuario serviceUsuario;

    @Test
    void naoDeveRedirecionarParaIndexQuandoLoginForInvalido() throws Exception {
        when(serviceUsuario.loginUser("usuario", Util.md5("senhaErrada"))).thenReturn(null);

        mockMvc.perform(post("/login")
                .param("user", "usuario")
                .param("senha", "senhaErrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"))
                .andExpect(redirectedUrl(null));

        verify(serviceUsuario, times(1)).loginUser("usuario", Util.md5("senhaErrada"));
    }

    @Test
    void deveRetornarIndexQuandoLoginForValido() throws Exception {
        Usuario usuario = criarUsuario("ana@email.com", "ana", Util.md5("senha123"));
        when(serviceUsuario.loginUser("ana", Util.md5("senha123"))).thenReturn(usuario);

        mockMvc.perform(post("/login")
                .param("user", "ana")
                .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andExpect(request().sessionAttribute("usuarioLogado", usuario));

        verify(serviceUsuario, times(1)).loginUser("ana", Util.md5("senha123"));
    }

    @Test
    void deveRedirecionarParaLoginQuandoSalvarUsuarioComSucesso() throws Exception {

        mockMvc.perform(post("/salvarUsuario")
                .param("email", "novo@email.com")
                .param("user", "novo")
                .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(serviceUsuario, times(1)).salvarUsuario(any(Usuario.class));
    }

    @Test
    void deveRetornarTelaDeCadastroAoAcessarCadastro() throws Exception {

        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    void deveInvalidarSessaoAoFazerLogout() throws Exception {
        Usuario usuario = criarUsuario("logado@email.com", "logado", "senha");

        mockMvc.perform(post("/logout").sessionAttr("usuarioLogado", usuario))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }
}
