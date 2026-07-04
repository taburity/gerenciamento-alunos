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
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void loginComCredenciaisInvalidas() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.post("/login")
                .param("user", "usuario_inexistente")
                .param("senha", "senha_errada"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                // Garante que a view retornada NÃO é a index (geralmente recarrega o login ou cadastro)
                .andExpect(MockMvcResultMatchers.view().name(org.hamcrest.Matchers.not("home/index")));
    }

    @Test
    public void retornarTelaLogin() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("usuario"))
                .andExpect(MockMvcResultMatchers.view().name("login/login"));
    }

    @Test
    public void retornarTelaCadastro() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/cadastro"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.model().attributeExists("usuario"))
                .andExpect(MockMvcResultMatchers.view().name("login/cadastro"));
    }

    @Test
    public void efetuarLogout() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.post("/logout"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("login/login"));
    }
}