package br.com.gerenciamento.controller;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void CredenciaisInvalidasNaoRedirecionaParaIndex() throws Exception {
        this.mockMvc.perform(post("/login")
                .param("user", "usuarioInvalido")
                .param("senha", "senhaInvalida"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"));
    }

    @Autowired
    private br.com.gerenciamento.service.ServiceUsuario serviceUsuario;

    @Test
    public void loginComCredenciaisValidasRetornaIndex() throws Exception {
        br.com.gerenciamento.model.Usuario usuario = new br.com.gerenciamento.model.Usuario();
        usuario.setEmail("teste.controller@email.com");
        usuario.setUser("testeControllerUser");
        usuario.setSenha("senhaValida123");
        this.serviceUsuario.salvarUsuario(usuario);

        this.mockMvc.perform(post("/login")
                .param("user", "testeControllerUser")
                .param("senha", "senhaValida123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void telaDeLoginRetornaViewLogin() throws Exception {
        this.mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));
    }

    @Test
    public void logoutInvalidaSessaoERetornaViewLogin() throws Exception {
        this.mockMvc.perform(post("/logout"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"));
    }

}
