package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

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

    @Test
    public void loginInvalido_naoRedirecionaParaIndex() throws Exception {
        mockMvc.perform(post("/login")
                        .param("user", "invalido")
                        .param("senha", "123"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }

    @Test
    public void loginValido_retornaIndex() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("teste@email.com");
        user.setUser("teste");
        user.setSenha(Util.md5("123"));

        usuarioRepository.save(user);

        mockMvc.perform(post("/login")
                        .param("user", "teste")
                        .param("senha", "123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void salvarUsuario_redirecionaParaLogin() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .param("email", "novo@email.com")
                        .param("senha", "123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    public void logout_retornaTelaLogin() throws Exception {
        mockMvc.perform(post("/logout"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));
    }

}
