package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import org.hamcrest.Matchers;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void loginCredenciaisInvalidasNaoRedirecionaParaIndex() throws Exception {
        mockMvc.perform(post("/login")
                        .param("user", "inexistente")
                        .param("senha", "errada123"))
                .andExpect(status().isOk())
                .andExpect(view().name(Matchers.not("home/index")))
                .andExpect(view().name(Matchers.not("redirect:/index")))
                .andExpect(model().attributeExists("msg"));
    }

    @Test
    public void loginPaginaForm() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void salvarUsuarioRedirecionaParaLogin() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "controller_test@email.com")
                        .param("user", "userController")
                        .param("senha", "senhaPass123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    private void cadastrarUsuario(String email, String user, String senha) throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        this.serviceUsuario.salvarUsuario(usuario);
    }
}
