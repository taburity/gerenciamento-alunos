package br.com.gerenciamento.service;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import jakarta.transaction.Transactional;
import org.junit.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void deveSalvarUsuario() throws Exception {
        Usuario u = new Usuario();
        u.setUser("josematheus");
        u.setEmail("jose@email.com");
        u.setSenha("123");

        serviceUsuario.salvarUsuario(u);

        Usuario salvo = usuarioRepository.findByEmail("jose@email.com");
        Assert.assertNotNull(salvo);
    }

    @Test
    public void naoDeveSalvarEmailRepetido() throws Exception {
        Usuario u1 = new Usuario();
        u1.setUser("user1");
        u1.setEmail("email@test.com");
        u1.setSenha("123");
        serviceUsuario.salvarUsuario(u1);

        Usuario u2 = new Usuario();
        u2.setUser("user2");
        u2.setEmail("email@test.com");
        u2.setSenha("456");

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(u2);
        });
    }

    @Test
    public void deveLogarUsuario() throws Exception {
        Usuario u = new Usuario();
        u.setUser("loginuser");
        u.setEmail("login@test.com");
        u.setSenha("123");
        serviceUsuario.salvarUsuario(u);

        Usuario logado = serviceUsuario.loginUser("loginuser", Util.md5("123"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginInvalidoRetornaNull() {
        Usuario logado = serviceUsuario.loginUser("naoexiste", "x");
        Assert.assertNull(logado);
    }
}
