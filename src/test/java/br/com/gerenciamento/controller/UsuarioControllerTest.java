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
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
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
    public void antesDeCadaTeste() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
    }

    private static String emailUnico() {
        return UUID.randomUUID() + "@teste.com";
    }

    private static String loginUnico() {
        return "u" + UUID.randomUUID().toString().substring(0, 8);
    }

    @Test
    public void postSalvarUsuarioComDadosValidosCadastraPeloServicoERedirecionaParaRaiz() throws Exception {
        String email = emailUnico();
        String login = loginUnico();
        String senhaPura = "senha123";

        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", email)
                        .param("user", login)
                        .param("senha", senhaPura))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario cadastrado = this.usuarioRepository.findByEmail(email);
        Assert.assertNotNull(cadastrado);
        Assert.assertEquals(login, cadastrado.getUser());
        Assert.assertNotEquals(senhaPura, cadastrado.getSenha());
        Assert.assertEquals(Util.md5(senhaPura), cadastrado.getSenha());
    }

    @Test
    public void postSalvarUsuarioComEmailJaCadastradoLancaEmailExistsExceptionESemDuplicar() throws Exception {
        String email = emailUnico();
        String primeiroLogin = loginUnico();
        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", email)
                        .param("user", primeiroLogin)
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection());

        ServletException excecao = Assert.assertThrows(ServletException.class, () -> {
            this.mockMvc.perform(post("/salvarUsuario")
                    .param("email", email)
                    .param("user", loginUnico())
                    .param("senha", "outra123"));
        });

        Assert.assertTrue(excecao.getCause() instanceof EmailExistsException);
        Assert.assertEquals(primeiroLogin, this.usuarioRepository.findByEmail(email).getUser());
    }

    @Test
    public void getRaizRetornaViewDeLoginComUsuarioVazio() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void postLoginComCredenciaisValidasRetornaIndexEGuardaUsuarioNaSessao() throws Exception {
        String email = emailUnico();
        String login = loginUnico();
        String senhaPura = "senha123";
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(login);
        usuario.setSenha(senhaPura);
        this.serviceUsuario.salvarUsuario(usuario);

        MvcResult resultado = this.mockMvc.perform(post("/login")
                        .param("user", login)
                        .param("senha", senhaPura))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andReturn();

        Usuario logado = (Usuario) resultado.getRequest().getSession().getAttribute("usuarioLogado");
        Assert.assertNotNull(logado);
        Assert.assertEquals(email, logado.getEmail());
    }
}