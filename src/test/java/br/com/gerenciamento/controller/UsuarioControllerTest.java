package br.com.gerenciamento.controller;

import org.junit.*;
import org.junit.runner.RunWith;
import org.hamcrest.Matchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;

import jakarta.transaction.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void testDeveAbrirTelaDeLogin() throws Exception {
        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("login/login"))
            .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void testDeveSalvarusuarioValido() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
            .param("user", "Ricardo")
            .param("email", "ricardo@gmail.com")
            .param("senha", "12345")
        )
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/"));

        Usuario usuario = serviceUsuario.loginUser("Ricardo", Util.md5("12345"));

        Assert.assertNotNull(usuario);
    }

    @Test
    public void testDeveLogarUsuarioValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardo");
        usuario.setEmail("ricardo@gmail.com");
        usuario.setSenha("12345");
        serviceUsuario.salvarUsuario(usuario);
        
        mockMvc.perform(post("/login")
            .param("user", "Ricardo")
            .param("senha", "12345")
        )
        .andExpect(status().isOk())
        .andExpect(view().name("home/index"))
        .andExpect(request().sessionAttribute("usuarioLogado", Matchers.hasProperty("user", Matchers.is("Ricardo"))));
    }

    @Test
    public void testNaoDeveLogarUsuarioInvalido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardo");
        usuario.setEmail("ricardo@gmail.com");
        usuario.setSenha("12345");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
            .param("user", "Ricardo")
            .param("senha", "senhaErrada")
        )
        .andExpect(view().name("login/cadastro"));
    }
}
