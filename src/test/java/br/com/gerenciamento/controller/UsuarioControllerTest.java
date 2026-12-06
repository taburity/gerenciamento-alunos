package br.com.gerenciamento.controller;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import jakarta.servlet.ServletException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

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

    @MockBean
    private ServiceUsuario serviceUsuario;

    private MockMvc mockMvc;

    @Before
    public void configurarMockMvc() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void salvarUsuarioValidoCadastraPeloServicoERedirecionaParaOLogin() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "lucas@exemplo.com")
                        .param("user", "lucas01")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        Mockito.verify(serviceUsuario).salvarUsuario(captor.capture());
        Usuario cadastrado = captor.getValue();
        Assert.assertEquals("lucas@exemplo.com", cadastrado.getEmail());
        Assert.assertEquals("lucas01", cadastrado.getUser());
        Assert.assertEquals("senha123", cadastrado.getSenha());
    }

    @Test
    public void salvarUsuarioComEmailJaCadastradoPropagaEmailExistsException() throws Exception {
        Mockito.doThrow(new EmailExistsException("Este email já esta cadastrado: lucas@exemplo.com"))
                .when(serviceUsuario).salvarUsuario(Mockito.any(Usuario.class));

        ServletException excecao = Assert.assertThrows(ServletException.class, () ->
                mockMvc.perform(post("/salvarUsuario")
                        .param("email", "lucas@exemplo.com")
                        .param("user", "lucas01")
                        .param("senha", "senha123")));

        Assert.assertTrue(excecao.getCause() instanceof EmailExistsException);
    }

    @Test
    public void loginComCredenciaisValidasAbreAHomeEGuardaOUsuarioNaSessao() throws Exception {
        Usuario cadastrado = new Usuario();
        cadastrado.setEmail("lucas@exemplo.com");
        cadastrado.setUser("lucas01");
        Mockito.when(serviceUsuario.loginUser("lucas01", Util.md5("senha123"))).thenReturn(cadastrado);

        MvcResult resultado = mockMvc.perform(post("/login")
                        .param("user", "lucas01")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andReturn();

        Assert.assertSame(cadastrado, resultado.getRequest().getSession().getAttribute("usuarioLogado"));
    }

    @Test
    public void paginaInicialRetornaAViewDeLoginComUmUsuarioVazio() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }
}
