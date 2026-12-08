package br.com.gerenciamento.controller;

import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private UsuarioController controller;

    @Autowired
    private UsuarioRepository repository;

    private MockMvc mvc;

    @Before
    public void configurar() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    public void salvarUsuarioValido() throws Exception {
        String email = "controller@teste.com";

        Assert.assertNull(repository.findByEmail(email));

        mvc.perform(post("/salvarUsuario")
            .param("email", email)
            .param("user", "usuarioController")
            .param("senha", "123456"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/"));

        Assert.assertNotNull(repository.findByEmail(email));
    }

    @Test
    public void abrirTelaLogin() throws Exception {
        mvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("login/login"))
            .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void abrirTelaCadastro() throws Exception {
        mvc.perform(get("/cadastro"))
            .andExpect(status().isOk())
            .andExpect(view().name("login/cadastro"))
            .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void abrirPaginaInicial() throws Exception {
        mvc.perform(get("/index"))
            .andExpect(status().isOk())
            .andExpect(view().name("home/index"))
            .andExpect(model().attributeExists("aluno"));
    }
}
