package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {
        Usuario user1 = new Usuario();
        user1.setEmail("duplicado@email.com");
        user1.setUser("usuario1");
        user1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(user1);

        Usuario user2 = new Usuario();
        user2.setEmail("duplicado@email.com");
        user2.setUser("usuario2");
        user2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(user2);
        });
    }

    @Test
    public void salvarUsuarioValido() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("novo@email.com");
        user.setUser("novoUser");
        user.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(user);

        Assert.assertNotNull(user.getId());
    }

    @Test
    public void loginUserValido() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login@email.com");
        user.setUser("userLogin");
        user.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(user);

        Usuario logado = this.serviceUsuario.loginUser("userLogin", Util.md5("minhasenha"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("login@email.com", logado.getEmail());
    }

    @Test
    public void loginUserInvalido() {
        Usuario logado = this.serviceUsuario.loginUser("inexistente", "senhaerrada");
        Assert.assertNull(logado);
    }
}