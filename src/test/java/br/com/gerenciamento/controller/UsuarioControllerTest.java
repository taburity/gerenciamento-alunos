package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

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
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void testSalvarUsuario() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("user", "Kaladin")
                        .param("email", "kaladin@gmail.com")
                        .param("senha", "123456"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario salvo = usuarioRepository.findByEmail("kaladin@gmail.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("Kaladin", salvo.getUser());
    }

    @Test
    public void testLoginValido() throws Exception {
        Usuario user = new Usuario();
        user.setUser("Dalinar");
        user.setSenha("123456");
        user.setEmail("dalinar@gmail.com");
        serviceUsuario.salvarUsuario(user);

        mockMvc.perform(post("/login")
                        .param("user", user.getUser())
                        .param("senha", "123456"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.notNullValue()));
    }

    @Test
    public void testLoginInvalido() throws Exception {
        Usuario user = new Usuario();
        user.setUser("Shani");
        user.setSenha("123456");
        user.setEmail("Arakis01@gmail.com");
        serviceUsuario.salvarUsuario(user);

        mockMvc.perform(post("/login")
                        .param("user", "Scytale")
                        .param("senha", "queimapedra"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(request().sessionAttributeDoesNotExist("usuarioLogado"));
    }

    @Test
    public void testLogoutValido() throws Exception {
        MockHttpSession session = new MockHttpSession();

        Usuario user = new Usuario();
        user.setUser("Shani");
        user.setSenha("123456");
        user.setEmail("Arakis01@gmail.com");
        serviceUsuario.salvarUsuario(user);

        session.setAttribute("usuariologado", user);
        mockMvc.perform(post("/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));

        Assert.assertTrue(session.isInvalid());
    }

}
