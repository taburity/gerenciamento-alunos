package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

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

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // O service e substituido por um mock: o teste foca no controller.
    @MockBean
    private ServiceUsuario serviceUsuario;

    // OBRIGATORIO: POST /salvarUsuario com usuario valido e e-mail novo
    // -> o service e chamado e a resposta redireciona para "/"
    @Test
    public void salvarUsuarioValidoChamaServiceERedirecionaParaRaiz() throws Exception {
        // Act + Assert (resposta)
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@teste.com")
                        .param("user", "novouser")
                        .param("senha", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        // Assert (o cadastro foi delegado ao service, com os dados enviados)
        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(serviceUsuario, times(1)).salvarUsuario(captor.capture());
        Assert.assertEquals("novo@teste.com", captor.getValue().getEmail());
        Assert.assertEquals("novouser", captor.getValue().getUser());
        Assert.assertEquals("123456", captor.getValue().getSenha());
    }

    @Test
    public void paginaInicialRetornaViewDeLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void cadastroRetornaViewDeCadastro() throws Exception {
        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void loginComCredenciaisValidasGuardaUsuarioNaSessaoEVaiParaIndex() throws Exception {
        // Arrange (o controller envia a senha ja criptografada em MD5 ao service)
        Usuario logado = new Usuario();
        logado.setUser("novouser");
        logado.setEmail("novo@teste.com");
        when(serviceUsuario.loginUser("novouser", Util.md5("123456"))).thenReturn(logado);

        // Act + Assert
        mockMvc.perform(post("/login")
                        .param("user", "novouser")
                        .param("senha", "123456"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado", logado));
    }
}