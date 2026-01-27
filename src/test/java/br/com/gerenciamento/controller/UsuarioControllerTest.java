package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import jakarta.transaction.Transactional;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    private Usuario usuario;

    @Before
    public void setup() throws Exception {
        usuario = new Usuario();
        usuario.setUser("luizinho");
        usuario.setEmail("luizinho@email.com");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);
    }

    @Test
    public void testCadastroView() throws Exception {
        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("usuario"))
                .andExpect(model().attribute("usuario", hasProperty("user", nullValue())));
    }

    @Test
    public void testSalvarUsuario() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("user", "maria")
                        .param("email", "maria@email.com")
                        .param("senha", "abcdef"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    public void testLoginComSucesso() throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/login")
                        .param("user", "luizinho")
                        .param("senha", "123456")
                        .session(session))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("aluno")) // index adiciona aluno
                .andExpect(request().sessionAttribute("usuarioLogado", notNullValue()));
    }

    @Test
    public void testLogout() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("usuarioLogado", usuario);

        mockMvc.perform(post("/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("usuario")) // redireciona para login
                .andExpect(request().sessionAttribute("usuarioLogado", nullValue()));
    }
}
