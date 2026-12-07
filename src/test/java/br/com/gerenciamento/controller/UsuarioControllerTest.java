package br.com.gerenciamento.controller;

import br.com.gerenciamento.service.ServiceUsuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.servlet.ModelAndView;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.argThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SpyBean
    private ServiceUsuario serviceUsuario;

    //Teste 1: Acessar página de login
    @Test
    public void acessarPaginaLogin() throws Exception {

        MvcResult resultado = mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("usuario"));
    }

    //Teste 2: Acessar página de cadastro
    @Test
    public void acessarPaginaCadastro() throws Exception {

        MvcResult resultado = mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("usuario"));
    }

    //Teste 3: Acessar página inicial
    @Test
    public void acessarPaginaIndex() throws Exception {

        MvcResult resultado = mockMvc.perform(get("/index"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andReturn();

        ModelAndView model = resultado.getModelAndView();

        Assert.assertNotNull(model);
        Assert.assertTrue(model.getModel().containsKey("aluno"));
    }

    //Teste 4: Salvar usuário com email novo
    @Test
    public void salvarUsuarioComEmailNovo() throws Exception {

        String email = "teste" + System.nanoTime() + "@email.com";

        mockMvc.perform(post("/salvarUsuario")
                        .param("email", email)
                        .param("user", "usuarioTeste")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(serviceUsuario).salvarUsuario(
                argThat(usuario ->
                        usuario.getEmail().equals(email)
                        && usuario.getUser().equals("usuarioTeste")
                )
        );
    }
}