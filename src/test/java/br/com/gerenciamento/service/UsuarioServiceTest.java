package br.com.gerenciamento.service;

import br.com.gerenciamento.util.Util;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("teste@email.com");
        user.setSenha("123");
        serviceUsuario.salvarUsuario(user);
        Assert.assertNotNull(user.getId());
    }

    @Test
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario user1 = new Usuario(); user1.setEmail("dup@email.com");
        user1.setSenha("123");
        Usuario user2 = new Usuario(); user2.setEmail("dup@email.com");
        user2.setSenha("456");
        serviceUsuario.salvarUsuario(user1);
        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(user2);
        });
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login@email.com");
        user.setUser("teste");
        user.setSenha("123");
        serviceUsuario.salvarUsuario(user);

        Usuario retorno = serviceUsuario.loginUser(
                "teste",
                Util.md5("123")
        );

        Assert.assertNotNull(retorno);
    }



    @Test
    public void loginInvalido() {
        Usuario retorno = serviceUsuario.loginUser("naoexiste@email.com", "123");
        Assert.assertNull(retorno);
    }
}
