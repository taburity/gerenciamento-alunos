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
    public void saveUser() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("test@email.com");
        usuario.setUser("userTest");
        usuario.setSenha("123456");
        
        serviceUsuario.salvarUsuario(usuario);
        
        Assert.assertNotNull(usuario.getId());
    }

    @Test(expected = EmailExistsException.class)
    public void saveUserDuplicated() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@email.com");
        usuario1.setUser("user1");
        usuario1.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@email.com");
        usuario2.setUser("user2");
        usuario2.setSenha("654321");
        serviceUsuario.salvarUsuario(usuario2);
    }
    
    @Test
    public void loginUser() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("loginUser");
        usuario.setSenha("123456"); 
        serviceUsuario.salvarUsuario(usuario); 

        Usuario usuarioLogado = serviceUsuario.loginUser("loginUser", Util.md5("123456"));
        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("loginUser", usuarioLogado.getUser());
    }

    @Test
    public void loginUserError() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("erro@email.com");
        usuario.setUser("erroUser");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);

        // Senha errada
        Usuario usuarioLogado = serviceUsuario.loginUser("erroUser", Util.md5("wrongpass"));
        Assert.assertNull(usuarioLogado);
    }
}