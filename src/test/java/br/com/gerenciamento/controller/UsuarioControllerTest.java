
package br.com.gerenciamento.controller;

import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.nullValue;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void exibirPaginaDeLogin() throws Exception {

        mockMvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(view().name("login/login"))
            .andExpect(model().attributeExists("usuario"))
            .andExpect(model().attribute(
                "usuario", instanceOf(Usuario.class)
            ));
    }

    @Test
    public void exibirFormularioDeCadastro() throws Exception {

        mockMvc.perform(get("/cadastro"))
            .andExpect(status().isOk())
            .andExpect(view().name("login/cadastro"))
            .andExpect(model().attributeExists("usuario"))
            .andExpect(model().attribute(
                "usuario", instanceOf(Usuario.class)
            ))
            .andExpect(model().attribute(
                "usuario", hasProperty("id", nullValue())
            ));
    }

    @Test
    public void cadastrarUsuarioValido() throws Exception {

        Assert.assertNull(
            usuarioRepository.findByEmail("mariana@email.com")
        );

        mockMvc.perform(post("/salvarUsuario")
                .param("user", "mariana")
                .param("email", "mariana@email.com")
                .param("senha", "senha123"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/"));

        Usuario resultado = usuarioRepository.findByEmail(
            "mariana@email.com"
        );

        Assert.assertNotNull(resultado);
        Assert.assertNotNull(resultado.getId());
        Assert.assertEquals("mariana", resultado.getUser());
        Assert.assertEquals(
            "mariana@email.com", resultado.getEmail()
        );
        Assert.assertEquals(
            Util.md5("senha123"), resultado.getSenha()
        );
    }

    @Test
    public void realizarLoginComCredenciaisValidas()
            throws Exception {

        Usuario usuario = new Usuario();
        usuario.setUser("fernanda");
        usuario.setEmail("fernanda@email.com");
        usuario.setSenha("senha123");

        serviceUsuario.salvarUsuario(usuario);

        mockMvc.perform(post("/login")
                .param("user", "fernanda")
                .param("senha", "senha123"))
            .andExpect(status().isOk())
            .andExpect(view().name("home/index"))
            .andExpect(model().attributeExists("aluno"))
            .andExpect(request().sessionAttribute(
                "usuarioLogado",
                hasProperty("id", is(usuario.getId()))
            ))
            .andExpect(request().sessionAttribute(
                "usuarioLogado",
                hasProperty("user", is("fernanda"))
            ));
    }
}
