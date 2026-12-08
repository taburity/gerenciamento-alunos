package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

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
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBanco() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuarioValidoRedirecionaParaLogin() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novousuario@teste.com")
                        .param("user", "novousuario")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario salvo = this.usuarioRepository.findByEmail("novousuario@teste.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("novousuario", salvo.getUser());
    }

    @Test
    public void abrirPaginaLogin() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void abrirPaginaCadastro() throws Exception {
        this.mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void loginComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("autentica@teste.com");
        usuario.setUser("userauth");
        usuario.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario);

        this.mockMvc.perform(post("/login")
                        .param("user", "userauth")
                        .param("senha", "123456"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.notNullValue()));
    }
}