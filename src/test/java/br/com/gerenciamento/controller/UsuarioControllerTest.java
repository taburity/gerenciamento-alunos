package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository repository;

    @Test
    public void getLogin() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void postSalvarUsuario() throws Exception {

        String email = "admin@gmail.com";

        Assert.assertNull(repository.findByEmail(email));

        mockMvc.perform(post("/salvarUsuario")
                .param("email", "admin@gmail.com")
                .param("senha", "admin")
                .param("user", "admin")
        )
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario usuarioSalvo = repository.findByEmail(email);

        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals(email, usuarioSalvo.getEmail());
        Assert.assertEquals("admin", usuarioSalvo.getUser());
    }

    @Test
    public void getCadastroUsuario() throws Exception {
        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void getIndex() throws Exception {
        mockMvc.perform(get("/index"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("aluno"));
    }

}
