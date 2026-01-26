package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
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
    public void loginSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("controller@login.com");
        usuario.setUser("userController");
        usuario.setSenha("1234");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "userController")
                        .param("senha", "1234"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void loginFalha() throws Exception {
        mockMvc.perform(post("/login")
                        .param("user", "usuarioInexistente")
                        .param("senha", "0000"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void cadastrarUsuario() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@teste.com")
                        .param("user", "novoUser")
                        .param("senha", "senhaNova"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"));
    }

    @Test
    public void paginaLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

}
