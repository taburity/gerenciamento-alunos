package br.com.gerenciamento.controller;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import jakarta.servlet.ServletException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ServiceUsuario serviceUsuario;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuarioValidoCadastraERedirecionaParaRaiz() throws Exception {
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@teste.com")
                        .param("user", "novoUser")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario salvo = this.usuarioRepository.findByEmail("novo@teste.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("novoUser", salvo.getUser());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void salvarUsuarioComEmailJaCadastradoLancaEmailExistsException() throws Exception {
        Usuario existente = new Usuario();
        existente.setEmail("repetido@teste.com");
        existente.setUser("primeiro");
        existente.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(existente);

        ServletException ex = Assert.assertThrows(ServletException.class, () ->
                this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", "repetido@teste.com")
                        .param("user", "segundo")
                        .param("senha", "outraSenha")));

        Assert.assertTrue(ex.getCause() instanceof EmailExistsException);
        Assert.assertEquals(1, this.usuarioRepository.count());
    }

    @Test
    public void telaDeLoginRetornaViewEUsuarioVazio() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void loginValidoRetornaIndexEGuardaUsuarioNaSessao() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setUser("loginUser");
        usuario.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario);

        this.mockMvc.perform(post("/login")
                        .param("user", "loginUser")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado",
                        org.hamcrest.Matchers.notNullValue()));
    }
}
