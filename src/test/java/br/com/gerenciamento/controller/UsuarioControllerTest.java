package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBanco() {
        usuarioRepository.deleteAll();
    }

    // salvarUsuario com dados válidos e e-mail novo
    @Test
    public void salvarUsuarioValidoCadastraERedirecionaParaRaiz() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@email.com")
                        .param("user", "novouser")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario salvo = usuarioRepository.findByEmail("novo@email.com");
        assertNotNull(salvo);
        assertEquals("novouser", salvo.getUser());
    }

    @Test
    public void paginaDeLoginRetornaViewEUsuarioVazio() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void paginaDeCadastroRetornaViewEUsuarioVazio() throws Exception {
        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void loginComCredenciaisValidasVaiParaIndex() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                .param("email", "login@email.com")
                .param("user", "loginuser")
                .param("senha", "senha123"));

        mockMvc.perform(post("/login")
                        .param("user", "loginuser")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.notNullValue()));
    }

    @Test
    public void loginComUsuarioInexistenteVaiParaCadastro() throws Exception {
        mockMvc.perform(post("/login")
                        .param("user", "naoexiste")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }
}
