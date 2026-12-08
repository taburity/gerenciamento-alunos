package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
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
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario u1 = new Usuario();
        u1.setEmail("teste@email.com");
        u1.setUser("usuario1");
        u1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(u1);

        Usuario u2 = new Usuario();
        u2.setEmail("teste@email.com");
        u2.setUser("usuario2");
        u2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(u2);
        });
    }

    @Test
    public void salvarUsuarioValido() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("valido@email.com");
        u.setUser("usuariovalido");
        u.setSenha("123456");
        this.serviceUsuario.salvarUsuario(u);

        Assert.assertNotNull(u.getId());
    }

    @Test
    public void salvarUsuariosEmailsDiferentes() throws Exception {
        Usuario u1 = new Usuario();
        u1.setEmail("user1@email.com");
        u1.setUser("user1");
        u1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(u1);

        Usuario u2 = new Usuario();
        u2.setEmail("user2@email.com");
        u2.setUser("user2");
        u2.setSenha("123456");
        this.serviceUsuario.salvarUsuario(u2);

        Assert.assertNotNull(u1.getId());
        Assert.assertNotNull(u2.getId());
    }

    @Test
    public void salvarUsuarioComDadosConferindo() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("confere@email.com");
        u.setUser("userconfere");
        u.setSenha("123456");
        this.serviceUsuario.salvarUsuario(u);

        Assert.assertTrue(u.getEmail().equals("confere@email.com"));
    }
}