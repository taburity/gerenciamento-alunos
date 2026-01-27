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

import static org.hamcrest.Matchers.notNullValue;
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
    public void salvarUsuario_DeveSalvarERedirecionar() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("email", "novousuario@gmail.com")
                        .param("user", "novousuario")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"))
                .andExpect(redirectedUrl("/"));
    }

    @Test
    public void login_ComCredenciaisValidas_DeveRedirecionarParaIndex() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@gmail.com");
        usuario.setUser("testuser");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);


        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("user", "testuser")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andExpect(request().sessionAttribute("usuarioLogado", notNullValue()));
    }

    @Test
    public void login_ComCredenciaisInvalidas_DeveRetornarParaCadastro() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("usuario@gmail.com");
        usuario.setUser("usuario");
        usuario.setSenha("senhaCorreta");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .param("user", "usuario")
                        .param("senha", "senhaErrada"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void logout_DeveInvalidarSessaoERedirecionar() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("logout@gmail.com");
        usuario.setUser("userlogout");
        usuario.setSenha("senha456");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/logout")
                        .sessionAttr("usuarioLogado", usuario))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }
}