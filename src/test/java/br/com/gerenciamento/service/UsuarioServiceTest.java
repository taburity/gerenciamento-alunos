package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.swing.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    private Usuario criarUsuarioPadrao(){
        Usuario usuario = new Usuario();
        usuario.setEmail("Usuario123@gmail.com");
        usuario.setSenha("12345678");
        usuario.setUser("Usuario123");
        return usuario;
    }

    @Test
    public void salvarEmailsIguais(){
        Usuario user = criarUsuarioPadrao();
        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(user);
            this.serviceUsuario.salvarUsuario(user);
        });
    }

    @Test
    public void usuarioIncorreto(){
        Usuario user = criarUsuarioPadrao();
        user.setUser("a");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(user);
        });
    }

    @Test
    public void login() throws Exception{
        Usuario user = criarUsuarioPadrao();
        this.serviceUsuario.salvarUsuario(user);
        Usuario login = this.serviceUsuario.loginUser(user.getUser(),br.com.gerenciamento.util.Util.md5("12345678"));
        Assert.assertEquals(user.getId(), login.getId());
    }

    @Test
    public void emailIncorreto(){
        Usuario user = criarUsuarioPadrao();
        user.setEmail("a");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(user);
        });
    }



}
