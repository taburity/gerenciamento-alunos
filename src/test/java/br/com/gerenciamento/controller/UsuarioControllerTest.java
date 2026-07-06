package br.com.gerenciamento.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import br.com.gerenciamento.service.ServiceUsuario;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceUsuario serviceUsuario;

    @Test
    public void loginCredenciaisInvalidas() throws Exception {

        Mockito.when(serviceUsuario.loginUser(Mockito.anyString(), Mockito.anyString()))
                .thenReturn(null);

     mockMvc.perform(post("/login")
             .param("user", "teste")
             .param("senha", "errada"))
             .andExpect(status().isOk())
             .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void abrirTelaLogin() throws Exception {

        mockMvc.perform(get("/"))
               .andExpect(status().isOk())
              .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void abrirTelaCadastro() throws Exception {

        mockMvc.perform(get("/cadastro"))
              .andExpect(status().isOk())
              .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void abrirTelaIndex() throws Exception {

        mockMvc.perform(get("/index"))
              .andExpect(status().isOk())
             .andExpect(model().attributeExists("aluno"));
    }
    
}