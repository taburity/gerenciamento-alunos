package br.com.gerenciamento.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void contextLoads() {
    }

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                .param("email", "integracao.usuario@gmail.com")
                .param("user", "userIntegracao")
                .param("senha", "000000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"));

        Assert.assertNotNull(this.usuarioRepository.findByEmail("integracao.usuario@gmail.com"));
    }

    @Test
    public void abrirTelaLogin() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void abrirTelaCadastro() throws Exception {
        this.mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void loginComUsuarioInvalido() throws Exception {
        this.mockMvc.perform(post("/login")
                .param("user", "naoExiste")
                .param("senha", "senhaErrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }
}