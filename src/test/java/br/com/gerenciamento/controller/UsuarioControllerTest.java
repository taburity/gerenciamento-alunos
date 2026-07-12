package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceUsuario serviceUsuario;



    @Test
    public void loginComCredenciaisInvalidasNaoRedirecionaParaIndex()
            throws Exception {

        when(serviceUsuario.loginUser(
                eq("usuarioInvalido"),
                any(String.class)
        )).thenReturn(null);

        mockMvc.perform(
                post("/login")
                        .param("email", "invalido@email.com")
                        .param("user", "usuarioInvalido")
                        .param("senha", "123456")
        )
        .andExpect(status().isOk())
        .andExpect(request()
                .sessionAttributeDoesNotExist("usuarioLogado"))
        .andExpect(resultado ->
                Assert.assertNotEquals(
                        "/index",
                        resultado.getResponse().getRedirectedUrl()
                )
        );

        verify(serviceUsuario).loginUser(
                "usuarioInvalido",
                Util.md5("123456")
        );
    }


    @Test
    public void loginComCredenciaisValidas() throws Exception {

        Usuario usuario = criarUsuario(
                "usuario@email.com",
                "usuarioValido",
                Util.md5("123456")
        );

        when(serviceUsuario.loginUser(
                "usuarioValido",
                Util.md5("123456")
        )).thenReturn(usuario);

        mockMvc.perform(
                post("/login")
                        .param("email", "usuario@email.com")
                        .param("user", "usuarioValido")
                        .param("senha", "123456")
        )
        .andExpect(status().isOk())
        .andExpect(request()
                .sessionAttribute("usuarioLogado", usuario));

        verify(serviceUsuario).loginUser(
                "usuarioValido",
                Util.md5("123456")
        );
    }

    @Test
    public void cadastrarUsuarioComSucesso() throws Exception {

        doNothing()
                .when(serviceUsuario)
                .salvarUsuario(any(Usuario.class));

        mockMvc.perform(
                post("/salvarUsuario")
                        .param("email", "novo@email.com")
                        .param("user", "novoUsuario")
                        .param("senha", "123456")
        )
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/"));

        verify(serviceUsuario)
                .salvarUsuario(any(Usuario.class));
    }

    @Test
    public void logoutInvalidaSessao() throws Exception {

        MockHttpSession session = new MockHttpSession();

        session.setAttribute(
                "usuarioLogado",
                criarUsuario(
                        "usuario@email.com",
                        "usuarioLogado",
                        "123456"
                )
        );

        mockMvc.perform(
                post("/logout")
                        .session(session)
        )
        .andExpect(status().isOk());

        Assert.assertTrue(session.isInvalid());
    }


    private Usuario criarUsuario(
            String email,
            String user,
            String senha) {

        Usuario usuario = new Usuario();

        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);

        return usuario;
    }
}