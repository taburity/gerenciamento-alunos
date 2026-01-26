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
    public void paginaLogin() throws Exception{
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void cadastrarUsuarioSucesso() throws Exception{
        this.mockMvc.perform(post("/salvarUsuario")
                .param("user", "admin")
                .param("senha", "admin")
                .param("email", "teste@gmail.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"));
    }

    @Test
    public void loginSucesso() throws Exception{
        Usuario usuario = new Usuario();
        usuario.setUser("jura");
        usuario.setSenha("juratop");
        usuario.setEmail("jura@gmail.com");
        serviceUsuario.salvarUsuario(usuario);

        this.mockMvc.perform(post("/login")
                .param("user", "jura")
                .param("senha", "juratop"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void loginFalha() throws Exception{
        this.mockMvc.perform(post("/login")
                .param("user", "usuario_inesistente")
                .param("senha", "ines123"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }
}
