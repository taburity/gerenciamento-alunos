package br.com.gerenciamento.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testLoginGet() throws Exception {
        mockMvc.perform(get("/"))
               .andExpect(status().isOk())
               .andExpect(view().name("login/login"));
    }

    @Test
    public void testIndexGet() throws Exception {
        mockMvc.perform(get("/index"))
               .andExpect(status().isOk())
               .andExpect(view().name("home/index"));
    }

    @Test
    public void testLoginInvalidoPost() throws Exception {
        mockMvc.perform(post("/login")
                .param("user", "inexistente")
                .param("senha", "errada"))
               .andExpect(status().isOk())
               .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void testSalvarUsuarioPost() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                .param("email", "novo@teste.com")
                .param("user", "novoUser")
                .param("senha", "senha123"))
               .andExpect(status().is3xxRedirection())
               .andExpect(view().name("redirect:/"));
    }
}
