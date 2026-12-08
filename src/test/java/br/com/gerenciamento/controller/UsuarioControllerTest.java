package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ServiceUsuario serviceUsuario;

    private MockMvc mockMvc;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
    }

    @Test
    @Transactional
    public void salvarUsuarioValido() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo.controller@email.com")
                        .param("user", "novouser")
                        .param("senha", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario usuarioSalvo = this.serviceUsuario.loginUser("novouser", Util.md5("123456"));
        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals("novo.controller@email.com", usuarioSalvo.getEmail());
        Assert.assertEquals("novouser", usuarioSalvo.getUser());
    }

    @Test
    @Transactional
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.ctrl@email.com");
        usuario.setUser("loginctrl");
        usuario.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario);

        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "loginctrl")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andReturn();

        Usuario usuarioLogado = (Usuario) result.getRequest().getSession().getAttribute("usuarioLogado");
        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("loginctrl", usuarioLogado.getUser());
    }

    @Test
    @Transactional
    public void loginUsuarioInexistente() throws Exception {
        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "inexistente99")
                        .param("senha", "senhaerrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"))
                .andReturn();

        Assert.assertNull(result.getRequest().getSession().getAttribute("usuarioLogado"));
    }

    @Test
    public void logoutDeveInvalidarSessao() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("logout.ctrl@email.com");
        usuario.setUser("logoutctrl");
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
