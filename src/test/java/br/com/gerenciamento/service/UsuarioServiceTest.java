package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("user@teste.com");
        user.setUser("user");
        user.setSenha("123");

        serviceUsuario.salvarUsuario(user);
        Assert.assertNotNull(user.getId());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario user1 = new Usuario();
        user1.setEmail("user@teste.com");
        user1.setUser("user1");
        user1.setSenha("123");
        serviceUsuario.salvarUsuario(user1);

        Usuario user2 = new Usuario();
        user2.setEmail("user@teste.com");
        user2.setUser("user2");
        user2.setSenha("123");
        serviceUsuario.salvarUsuario(user2);
    }

    @Test
    public void loginUserSucesso() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("user@service.com");
        user.setUser("user");
        user.setSenha("123");
        serviceUsuario.salvarUsuario(user);


        Usuario logado = serviceUsuario.loginUser("user", Util.md5("123"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginUserFalha() {
        Usuario logado = serviceUsuario.loginUser("inexistente", "senhaerrada");
        Assert.assertNull(logado);
    }
}