package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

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
    private ServiceUsuario serviceUsuario;

    @Test
    public void cadastrarUsuario_DeveSalvarERedirecionar() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("user", "novoUsuario")
                        .param("senha", "123456")
                        .param("email", "novo@teste.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"));
    }

    @Test
    public void loginUsuario_ComCredenciaisValidas_DeveLogarERetornarIndex() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("usuarioLogin");
        usuario.setSenha("senha123");
        usuario.setEmail("login@teste.com");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("user", "usuarioLogin")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.notNullValue()));
    }

    @Test
    public void loginUsuario_ComSenhaInvalida_DeveFalharERetornarCadastro() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("usuarioTeste");
        usuario.setSenha("senhaCorreta");
        usuario.setEmail("teste@teste.com");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "usuarioTeste")
                        .param("senha", "senhaErrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(request().sessionAttribute("usuarioLogado", org.hamcrest.Matchers.nullValue()));
    }

    @Test
    public void logout_DeveInvalidarSessaoERetornarLogin() throws Exception {
        mockMvc.perform(post("/logout"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));
    }
}