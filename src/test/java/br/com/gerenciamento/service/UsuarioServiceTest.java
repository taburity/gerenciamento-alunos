package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import br.com.gerenciamento.util.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;


@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario()
            throws Exception {

        Usuario user1 = new Usuario();
        user1.setUser("ronaldo");
        user1.setEmail("ronaldo@email.com");
        user1.setSenha("111");

        serviceUsuario.salvarUsuario(user1);

        Usuario user2 = new Usuario();
        user2.setUser("rony");
        user2.setEmail("ronaldo@email.com");
        user2.setSenha("222");

        Assert.assertThrows(EmailExistsException.class, () -> serviceUsuario.salvarUsuario(user2));
    }

    @Test
    public void emailDup() throws Exception {
        Usuario user1 = new Usuario(); user1.setEmail("emaildup@email.com");
        user1.setSenha("123456");
        Usuario user2 = new Usuario(); user2.setEmail("emaildup@email.com");
        user2.setSenha("78987");
        serviceUsuario.salvarUsuario(user1);
        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(user2);
        });
    }

    @Test
    public void loginVal() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login@email.com");
        user.setUser("sukseço");
        user.setSenha("123456");
        serviceUsuario.salvarUsuario(user);

        Usuario retorno = serviceUsuario.loginUser("sukseço", Util.md5("123456"));

        Assert.assertNotNull(retorno);
    }


    @Test
    public void loginInval() {
        Usuario retorno = serviceUsuario.loginUser("inexiste@email.com", "123456");
        Assert.assertNull(retorno);
    }
}