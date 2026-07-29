package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario createUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void loginWithInvalidCredentialsDoesNotRedirectToIndex() throws Exception {
        Usuario usuario = createUsuario("logininvalid@dominio.com", "usuario", Util.md5("senha"));
        usuarioRepository.save(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "usuario")
                        .param("senha", "senhaErrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void loginWithValidCredentialsRedirectsToIndexView() throws Exception {
        Usuario usuario = createUsuario("loginvalid@dominio.com", "usuarioValido", Util.md5("senha123"));
        usuarioRepository.save(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "usuarioValido")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void salvarUsuarioRedirectsToRoot() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@dominio.com")
                        .param("user", "novoUsuario")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    public void cadastroPageReturnsCadastroView() throws Exception {
        mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }
}

