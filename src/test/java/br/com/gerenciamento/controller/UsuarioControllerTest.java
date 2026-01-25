package br.com.gerenciamento.controller;

import static org.hamcrest.Matchers.notNullValue;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void deveAbrirFormularioDeCadastro() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/cadastro"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("login/cadastro"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("usuario"));
    }

    @Test
    public void deveSalvarUsuario() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.post("/salvarUsuario")
                .param("email", "jonh.doe@example.com")
                .param("user", "jonh_doe")
                .param("senha", "password"))
                .andExpect(MockMvcResultMatchers.status().is3xxRedirection())
                .andExpect(MockMvcResultMatchers.redirectedUrl("/"));

        Assert.assertEquals(this.usuarioRepository.count(), 1);
    }

    @Test
    public void deveLogarUsuario() throws Exception {
        String user = "jonh_doe";
        String email = "jonh.doe@example.com";
        String senha = "password";

        Usuario usuario = new Usuario();
        usuario.setUser(user);
        usuario.setEmail(email);
        usuario.setSenha(senha);

        this.serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(MockMvcRequestBuilders.post("/login")
                .param("user", usuario.getUser())
                .param("email", usuario.getEmail())
                .param("senha", senha))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("home/index"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("aluno"))
                .andExpect(MockMvcResultMatchers.request().sessionAttribute("usuarioLogado", notNullValue()));
    }

    @Test
    public void deveDeslogarUsuario() throws Exception {
        String user = "jonh_doe";
        String email = "jonh.doe@example.com";
        String senha = "password";

        Usuario usuario = new Usuario();
        usuario.setUser(user);
        usuario.setEmail(email);
        usuario.setSenha(senha);

        this.serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(MockMvcRequestBuilders.post("/login")
                .param("user", usuario.getUser())
                .param("email", usuario.getEmail())
                .param("senha", senha))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("home/index"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("aluno"))
                .andExpect(MockMvcResultMatchers.request().sessionAttribute("usuarioLogado", notNullValue()));

        mockMvc.perform(MockMvcRequestBuilders.post("/logout"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("login/login"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("usuario"))
                .andExpect(MockMvcResultMatchers.request().sessionAttributeDoesNotExist("usuarioLogado"));
    }
}
