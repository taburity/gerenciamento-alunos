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
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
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

    @Autowired
    private ServiceUsuario usuarioService;

    private Usuario criarUsuario() {
        Usuario usuario = new Usuario();

        usuario.setEmail("ivieri.gomes@gmail.com");
        usuario.setUser("Ivieri");
        usuario.setSenha("senhaSuperForte");

        return usuario;
    }

    @Test
    public void deveSalvarUsuarioValido() throws Exception {
        mockMvc.perform(post("/salvarUsuario")
                .param("email", "ronaldinho.silva@gmail.com")
                .param("user", "Ronaldinho")
                .param("senha", "superSenhaRonaldinho"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        Assert.assertFalse(usuarioRepository.findAll().isEmpty());
        Assert.assertNotNull(usuarioRepository.findByEmail("ronaldinho.silva@gmail.com"));
    }

    @Test
    public void deveRealizarLoginComCredenciaisValidas() throws Exception {
        Usuario usuario = criarUsuario();
        String senhaOriginal = usuario.getSenha();

        usuarioService.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", usuario.getUser())
                        .param("senha", senhaOriginal))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andExpect(model().attributeExists("aluno"))
                .andExpect(request().sessionAttribute("usuarioLogado", usuario));
    }

    @Test
    public void naoDeveRealizarLoginComCredenciaisInvalidas() throws Exception {
        Usuario usuario = criarUsuario();

        usuarioService.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                        .param("user", "NaoSouEu")
                        .param("senha", "senhaUltraFraca"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/cadastro"))
                .andExpect(request().sessionAttributeDoesNotExist("usuarioLogado"));
    }

    @Test
    public void deveRealizarLogoutEInvalidarSessao() throws Exception {
        MockHttpSession session = new MockHttpSession();

        session.setAttribute("usuarioLogado", criarUsuario());

        mockMvc.perform(post("/logout").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));

        Assert.assertTrue(session.isInvalid());
    }
}
