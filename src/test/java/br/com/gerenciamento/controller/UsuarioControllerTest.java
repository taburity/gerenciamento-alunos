package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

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
    public void loginComCredenciaisInvalidasNaoDeveIrParaIndex() throws Exception {
        // Envia os parâmetros mockados simulando credenciais erradas
        this.mockMvc.perform(MockMvcRequestBuilders.post("/login")
                .param("user", "usuario_invalido_de_teste")
                .param("senha", "senha_errada"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                // Garante de forma direta que a view retornada NÃO é a home/index
                .andExpect(MockMvcResultMatchers.view().name("login/cadastro"));
    }

    @Test
    public void acessarTelaLogin() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("login/login"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("usuario"));
    }

    @Test
    public void acessarTelaCadastro() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.get("/cadastro"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("login/cadastro"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("usuario"));
    }

    @Test
    public void efetuarLogout() throws Exception {
        this.mockMvc.perform(MockMvcRequestBuilders.post("/logout"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("login/login"));
    }
}