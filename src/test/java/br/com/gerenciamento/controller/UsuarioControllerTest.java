package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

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

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario criarUsuarioPadrao() {
        Usuario usuario = new Usuario();
        String sufixo = String.valueOf(System.currentTimeMillis() % 1000000);
        usuario.setEmail("usuario" + sufixo + "@gmail.com");
        usuario.setUser("usr" + sufixo);
        usuario.setSenha("12345678");
        return usuario;
    }

    @Test
    public void salvarUsuario() throws Exception {
        String sufixo = String.valueOf(System.currentTimeMillis() % 1000000);
        String email = "novo" + sufixo + "@gmail.com";
        String user = "usr" + sufixo;

        this.mockMvc.perform(post("/salvarUsuario")
                        .param("email", email)
                        .param("user", user)
                        .param("senha", "12345678"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Usuario salvo = this.usuarioRepository.findByEmail(email);
        Assert.assertNotNull(salvo);
        Assert.assertEquals(user, salvo.getUser());
    }

    @Test
    public void carregarTelaLogin() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void carregarTelaCadastro() throws Exception {
        this.mockMvc.perform(get("/cadastro"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void realizarLogin() throws Exception {
        Usuario usuario = criarUsuarioPadrao();
        String senhaOriginal = usuario.getSenha();
        this.serviceUsuario.salvarUsuario(usuario);

        MvcResult result = this.mockMvc.perform(post("/login")
                        .param("user", usuario.getUser())
                        .param("senha", senhaOriginal))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andReturn();

        Usuario logado = (Usuario) result.getRequest().getSession().getAttribute("usuarioLogado");
        Assert.assertNotNull(logado);
        Assert.assertEquals(usuario.getId(), logado.getId());
    }
}