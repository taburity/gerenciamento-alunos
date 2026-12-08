
package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private br.com.gerenciamento.repository.UsuarioRepository usuarioRepository;

    @SpyBean
    private ServiceUsuario serviceUsuario;

    // Teste 1: verifica a página inicial de login
    @Test
    public void abrirPaginaLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    // Teste 2: verifica a página de cadastro de usuário
    @Test
    public void abrirPaginaCadastro() throws Exception {
        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    // Teste 3: verifica o cadastro e a chamada ao serviço
    @Test
    public void cadastrarUsuarioValido() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@email.com")
                        .param("user", "usuarioNovo")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(serviceUsuario, times(1))
                .salvarUsuario(any(Usuario.class));

        Usuario usuarioSalvo =
                usuarioRepository.findByEmail("novo@email.com");

        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals(Util.md5("senha123"), usuarioSalvo.getSenha());
    }

    // Teste 4: verifica o login com credenciais válidas
    @Test
    public void realizarLoginValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("usuarioLogin");
        usuario.setSenha("senha123");

        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "usuarioLogin")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andExpect(request().sessionAttribute(
                        "usuarioLogado", org.hamcrest.Matchers.notNullValue()));
    }
}
