package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.service.ServiceUsuario;
import br.com.gerenciamento.util.Util;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UsuarioControllerTest {

    @Autowired
    private UsuarioController usuarioController;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario usuario;

    @BeforeEach
    public void setup() throws Exception {
        usuarioRepository.deleteAll();
        //criando um usuário base
        usuario = new Usuario();
        usuario.setUser("teste");
        usuario.setEmail("teste@email.com");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);
    }

    @Test
    public void abrirLoginTest() {
        ModelAndView mv = usuarioController.login();
        assertEquals("login/login", mv.getViewName()); //achei necessario os dois asserts
        assertNotNull(mv.getModel().get("usuario"));
    }

    @Test
    public void abrirTelaCadastro() {
        ModelAndView mv = usuarioController.cadastrar();
        assertEquals("login/cadastro", mv.getViewName());
        assertNotNull(mv.getModel().get("usuario"));
    }

    @Test
    public void salvarUsuarioERedirecionarTest() throws Exception {
        Usuario novo = new Usuario();
        novo.setUser("novoUser");
        novo.setEmail("novo@email.com");
        novo.setSenha("senha");

        ModelAndView mv = usuarioController.cadastrar(novo);
        assertEquals("redirect:/", mv.getViewName());

        // Verifica se o usuário foi realmente salvo
        Usuario salvo = serviceUsuario.loginUser("novoUser", Util.md5("senha"));
        assertNotNull(salvo);
        assertEquals("novoUser", salvo.getUser());
    }

    @Test
    public void logoutInvalidaSessaoTest() {
        HttpSession session = new MockHttpSession();
        session.setAttribute("usuarioLogado", usuario);

        ModelAndView mv = usuarioController.logout(session);
        assertEquals("login/login", mv.getViewName());
    }
}
