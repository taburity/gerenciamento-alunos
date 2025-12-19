package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    // --- TESTE 1: Carregar Página de Login (GET) ---
    @Test
    public void loginPage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    // --- TESTE 2: Salvar Usuário (POST) ---
    @Test
    public void salvarUsuario() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                .param("user", "usuario.controller")
                .param("senha", "123456")
                .param("email", "controller@teste.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/"));
    }

    // --- TESTE 3: Login com Sucesso (POST) ---
    @Test
    public void loginSucesso() throws Exception {
        // Cria usuário no banco antes
        Usuario usuario = new Usuario();
        usuario.setUser("login.user");
        usuario.setSenha("123456"); 
        usuario.setEmail("login@teste.com");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                .param("user", "login.user")
                .param("senha", "123456")) 
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    // --- TESTE 4: Login com Falha (Senha errada) ---
    @Test
    public void loginFalha() throws Exception {
        // Cria usuário no banco
        Usuario usuario = new Usuario();
        usuario.setEmail("falha@teste.com");
        usuario.setUser("falha.user");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                .param("user", "falha.user")
                .param("senha", "senhaErrada")) 
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro")) 
                .andExpect(model().attributeExists("usuario")); 
    }
}