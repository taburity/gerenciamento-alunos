package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import jakarta.transaction.Transactional;
import org.junit.Assert;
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
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void inserirUsuarioValido() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                .param("email", "usuario@teste.com")
                .param("user", "teste")
                .param("senha", "123456"))

                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario usuarioSalvo = usuarioRepository.findByUser("teste");
        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals("usuario@teste.com", usuarioSalvo.getEmail());
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginSucesso");
        usuario.setSenha("123456");
        usuario.setEmail("usuario@teste.com");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                .param("user", "loginSucesso")
                .param("senha", "123456"))

                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.notNullValue()));
    }

    @Test
    public void loginComSenhaErrada() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginErro");
        usuario.setSenha("123");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "loginErro")
                        .param("senha", "senhaErrada"))

                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.nullValue()));
    }

    @Test
    public void logout() throws Exception {
        mockMvc.perform(post("/logout"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.nullValue()));
    }
}
