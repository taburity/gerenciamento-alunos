package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("userTest");
        usuario.setEmail("test@email.com");
        usuario.setSenha("123456");
        
        serviceUsuario.salvarUsuario(usuario);
        
        Assert.assertNotNull(usuario.getId());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioEmailExistente() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUser("user1");
        usuario1.setEmail("repetido@email.com");
        usuario1.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setUser("user2");
        usuario2.setEmail("repetido@email.com");
        usuario2.setSenha("654321");
        
        serviceUsuario.salvarUsuario(usuario2);
    }

    @Test
    public void loginUser() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginUser");
        usuario.setEmail("login@email.com");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("loginUser", Util.md5("senha123"));
        Assert.assertNotNull(logado);
    }
    
    @Test
    public void loginUserErroSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginErro");
        usuario.setEmail("erro@email.com");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("loginErro", Util.md5("senhaErrada"));
        Assert.assertNull(logado);
    }
}