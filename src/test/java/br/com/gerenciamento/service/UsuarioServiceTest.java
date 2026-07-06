package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {

        Usuario usuario = new Usuario();
        usuario.setEmail("usuario1@email.com");
        usuario.setUser("usuario1");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioEmailDuplicado() throws Exception {

        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@email.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@email.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("654321");

        serviceUsuario.salvarUsuario(usuario1);
        serviceUsuario.salvarUsuario(usuario2);
    }

    @Test
    public void loginUsuarioInexistente() {

        Usuario usuario = serviceUsuario.loginUser(
                "usuario_que_nao_existe",
                "senha_errada"
        );

        Assert.assertNull(usuario);
    }

    @Test
    public void loginSenhaIncorreta() throws Exception {

        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");
        usuario.setUser("teste");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Usuario login = serviceUsuario.loginUser(
                "teste",
                "senha_errada"
        );

        Assert.assertNull(login);
    }

}