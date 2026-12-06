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
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("novo.usuario@teste.com");
        usuario.setUser("novousuario");
        usuario.setSenha("senha123");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
        Assert.assertEquals(Util.md5("senha123"), usuario.getSenha());
    }

    @Test
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@teste.com");
        usuario1.setUser("userum");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@teste.com");
        usuario2.setUser("userdois");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void loginUserValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.valido@teste.com");
        usuario.setUser("loginvalido");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("loginvalido", Util.md5("minhasenha"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("login.valido@teste.com", logado.getEmail());
    }

    @Test
    public void loginUserInvalido() {
        Usuario logado = this.serviceUsuario.loginUser("usuarioInexistente", "senhaErrada");
        Assert.assertNull(logado);
    }
}