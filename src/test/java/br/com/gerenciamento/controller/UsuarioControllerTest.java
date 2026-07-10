package br.com.gerenciamento.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioControllerTest {

    private MockMvc mockMvc;

    @Autowired
    private UsuarioController usuarioController;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(this.usuarioController).build();
    }

    @Test
    public void retornarTelaLogin() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk());
    }

    @Test
    public void retornarTelaCadastro() throws Exception {
        this.mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk());
    }

    @Test
    public void efetuarLoginInvalido() throws Exception {
        this.mockMvc.perform(post("/login")
                .param("user", "usuarioInexistente")
                .param("senha", "123"))
                .andExpect(status().isOk()); 
    }

    @Test
    public void acessarIndexHome() throws Exception {
        this.mockMvc.perform(get("/index"))
                .andExpect(status().isOk());
    }
}