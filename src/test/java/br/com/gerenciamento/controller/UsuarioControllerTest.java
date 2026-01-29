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
    public void testSalvarUsuario() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                .param("email", "novo_usuario@teste.com")
                .param("user", "novouser")
                .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"));
    }

    @Test
    public void testLoginSucesso() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login_test@teste.com");
        user.setUser("loginuser");
        user.setSenha("123456");
        serviceUsuario.salvarUsuario(user);

        mockMvc.perform(post("/login")
                .param("user", "loginuser")
                .param("senha", "123456"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void testLoginFalha() throws Exception {
        mockMvc.perform(post("/login")
                .param("user", "usuario_inexistente")
                .param("senha", "senha_errada"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("msg"))
                .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void testLogout() throws Exception {
        mockMvc.perform(post("/logout"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));
    }
}