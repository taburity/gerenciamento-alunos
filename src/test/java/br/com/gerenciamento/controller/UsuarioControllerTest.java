package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import jakarta.servlet.http.HttpSession;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBase() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuarioValido() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo.usuario@email.com")
                        .param("user", "novouser")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario usuarioSalvo = this.usuarioRepository.findByEmail("novo.usuario@email.com");
        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals("novouser", usuarioSalvo.getUser());
        Assert.assertEquals(Util.md5("senha123"), usuarioSalvo.getSenha());
    }

    @Test
    public void loginComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("valido@email.com");
        usuario.setUser("uservalido");
        usuario.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario);

        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "uservalido")
                        .param("senha", "123456"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andReturn();

        HttpSession session = result.getRequest().getSession(false);
        Assert.assertNotNull(session);
        Usuario usuarioLogado = (Usuario) session.getAttribute("usuarioLogado");
        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("uservalido", usuarioLogado.getUser());
    }

    @Test
    public void loginComCredenciaisInvalidas() throws Exception {
        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "inexistente")
                        .param("senha", "senhaErrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"))
                .andReturn();

        HttpSession session = result.getRequest().getSession(false);
        Assert.assertTrue(session == null || session.getAttribute("usuarioLogado") == null);
    }

    @Test
    public void logoutDeveInvalidarSessaoERetornarLogin() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("logout@email.com");
        usuario.setUser("userlogout");
        usuario.setSenha("123456");

        MockHttpSession session = new MockHttpSession();
        session.setAttribute("usuarioLogado", usuario);

        this.mockMvc.perform(post("/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));

        Assert.assertTrue(session.isInvalid());
    }
}

