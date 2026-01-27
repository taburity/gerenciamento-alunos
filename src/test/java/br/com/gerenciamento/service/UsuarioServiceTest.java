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
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");
        usuario.setUser("testeUser");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioSalvo = serviceUsuario.loginUser("testeUser", Util.md5("123456"));
        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals("teste@email.com", usuarioSalvo.getEmail());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioComEmailExistente() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@email.com");
        usuario1.setUser("user1");
        usuario1.setSenha("123");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@email.com"); // Mesmo email
        usuario2.setUser("user2");
        usuario2.setSenha("456");
        serviceUsuario.salvarUsuario(usuario2);
    }

    @Test
    public void loginUserSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("loginUser");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("loginUser", Util.md5("senha123"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginUserFalhaSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("falha@email.com");
        usuario.setUser("falhaUser");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("falhaUser", Util.md5("senhaErrada"));
        Assert.assertNull(logado);
    }
}