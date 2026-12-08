package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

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
    public void salvarUsuarioValido() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@ufape.edu.br")
                        .param("user", "novousuario")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario salvo = this.usuarioRepository.findByEmail("novo@ufape.edu.br");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("novousuario", salvo.getUser());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void loginUsuarioValidoCriaSessao() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@ufape.edu.br");
        usuario.setUser("usuarioLog");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "usuarioLog")
                        .param("senha", "minhasenha"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andReturn();

        Usuario logado = (Usuario) result.getRequest().getSession().getAttribute("usuarioLogado");
        Assert.assertNotNull(logado);
        Assert.assertEquals("usuarioLog", logado.getUser());
    }

    @Test
    public void loginUsuarioInvalidoRetornaCadastro() throws Exception {
        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", "naoexiste")
                        .param("senha", "qualquer"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andReturn();

        Assert.assertNull(result.getRequest().getSession().getAttribute("usuarioLogado"));
    }

    @Test
    public void logoutInvalidaSessaoERetornaLogin() throws Exception {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("usuarioLogado", new Usuario());

        this.mockMvc.perform(post("/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));

        Assert.assertTrue(session.isInvalid());
    }
}
