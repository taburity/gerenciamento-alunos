package br.com.gerenciamento.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void login() throws Exception { // OBRIGATÓRIO #2
        this.mockMvc.perform(post("/login")
                        .param("username", "invalido")
                        .param("password", "errada"))
                .andExpect(status().isOk()) // Costuma retornar 200 re-renderizando o form com erro
                .andExpect(view().name("login/login")) // Garante que NÃO redirecionou para /index
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void testTelaLogin() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));
    }

    @Test
    public void testTelaCadastro() throws Exception {
        this.mockMvc.perform(get("/cadastrar"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void testLogout() throws Exception {
        this.mockMvc.perform(post("/logout"))
                .andExpect(status().is3xxRedirection());
    }
}