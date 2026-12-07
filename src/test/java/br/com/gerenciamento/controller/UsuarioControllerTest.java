package br.com.gerenciamento.controller;

import org.springframework.boot.test.mock.mockito.SpyBean;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import jakarta.servlet.ServletException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest(properties = "spring.datasource.url=jdbc:hsqldb:mem:usuarioControllerTest")
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @SpyBean
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario criarUsuario(String user, String email, String senha) {
        Usuario usuario = new Usuario();
        usuario.setUser(user);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioValidoCadastraERedirecionaParaRaiz() throws Exception {
        Assert.assertNull(this.usuarioRepository.findByEmail("fernando@email.com"));

        this.mockMvc.perform(post("/salvarUsuario")
                        .param("user", "fernando")
                        .param("email", "fernando@email.com")
                        .param("senha", "senha123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        verify(this.serviceUsuario).salvarUsuario(any(Usuario.class));

        Usuario salvo = this.usuarioRepository.findByEmail("fernando@email.com");

        Assert.assertNotNull(salvo);
        Assert.assertEquals("fernando", salvo.getUser());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void salvarUsuarioComEmailExistenteLancaExcecaoENaoDuplica() throws Exception {
        this.serviceUsuario.salvarUsuario(criarUsuario("primeiro", "duplicado@email.com", "123456"));

        ServletException excecao = Assert.assertThrows(ServletException.class, () ->
                this.mockMvc.perform(post("/salvarUsuario")
                        .param("user", "segundo")
                        .param("email", "duplicado@email.com")
                        .param("senha", "654321")));

        Assert.assertTrue(excecao.getCause() instanceof EmailExistsException);
        Assert.assertEquals("primeiro", this.usuarioRepository.findByEmail("duplicado@email.com").getUser());
    }

    @Test
    public void paginaInicialRetornaViewDeLoginComUsuarioNoModel() throws Exception {
        this.mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("login/login"))
                .andExpect(model().attributeExists("usuario"));
    }

    @Test
    public void loginComCredenciaisCorretasRetornaHomeEGuardaUsuarioNaSessao() throws Exception {
        this.serviceUsuario.salvarUsuario(criarUsuario("gabriel", "gabriel@email.com", "senha123"));

        MvcResult resultado = this.mockMvc.perform(post("/login")
                        .param("user", "gabriel")
                        .param("senha", "senha123"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"))
                .andReturn();

        Usuario logado = (Usuario) resultado.getRequest().getSession().getAttribute("usuarioLogado");

        Assert.assertNotNull(logado);
        Assert.assertEquals("gabriel@email.com", logado.getEmail());
    }
}
