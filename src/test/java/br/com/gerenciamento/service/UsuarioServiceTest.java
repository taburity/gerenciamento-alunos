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
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@email.com");
        usuario1.setUser("userDuplicado1");
        usuario1.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@email.com");
        usuario2.setUser("userDuplicado2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("usuario1@email.com");
        usuario.setUser("usuario1");
        usuario.setSenha("senha123");

        serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId());
    }

    @Test
    public void loginUserSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("userLogin");
        usuario.setSenha("senhaSecret");

        serviceUsuario.salvarUsuario(usuario);

        Usuario loggedUser = serviceUsuario.loginUser("userLogin", Util.md5("senhaSecret"));
        Assert.assertNotNull(loggedUser);
        Assert.assertEquals("login@email.com", loggedUser.getEmail());
    }

    @Test
    public void loginUserInvalido() {
        Usuario loggedUser = serviceUsuario.loginUser("usuarioInexistente", "senhaIncorreta");
        Assert.assertNull(loggedUser);
    }
}
