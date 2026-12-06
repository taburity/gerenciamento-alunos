package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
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
    public void salvarUsuarioController() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "controller_save@email.com")
                        .param("user", "userController")
                        .param("senha", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario autenticado = this.serviceUsuario.loginUser("userController", br.com.gerenciamento.util.Util.md5("123456"));
        Assert.assertNotNull(autenticado);
    }

    @Test
    public void loginValidoController() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login_ctrl@email.com");
        user.setUser("userLoginCtrl");
        user.setSenha("senhaCtrl");
        this.serviceUsuario.salvarUsuario(user);

        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "userLoginCtrl")
                        .param("senha", "senhaCtrl"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andReturn();

        Assert.assertNotNull(result.getRequest().getSession().getAttribute("usuarioLogado"));
    }

    @Test
    public void loginInvalidoController() throws Exception {
        this.mockMvc.perform(post("/login")
                        .param("user", "naoExisteCtrl")
                        .param("senha", "errada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void logoutController() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("usuarioLogado", new Usuario());

        this.mockMvc.perform(post("/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));

        Assert.assertTrue(session.isInvalid());
    }
}