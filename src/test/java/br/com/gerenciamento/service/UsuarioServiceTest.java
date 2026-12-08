package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import jakarta.transaction.Transactional;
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
    @Transactional
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado.service@email.com");
        usuario1.setUser("usuarioUm");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado.service@email.com");
        usuario2.setUser("usuarioDois");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    @Transactional
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("sucesso.service@email.com");
        usuario.setUser("joaosucesso");
        usuario.setSenha("senha123");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
        Assert.assertEquals(Util.md5("senha123"), usuario.getSenha());
    }

    @Test
    @Transactional
    public void loginUserComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.valido@email.com");
        usuario.setUser("fabiologin");
        usuario.setSenha("segredo123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = this.serviceUsuario.loginUser("fabiologin", Util.md5("segredo123"));

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("login.valido@email.com", usuarioLogado.getEmail());
        Assert.assertEquals("fabiologin", usuarioLogado.getUser());
    }

    @Test
    @Transactional
    public void loginUserComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.invalido@email.com");
        usuario.setUser("claralogin");
        usuario.setSenha("correta123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = this.serviceUsuario.loginUser("claralogin", Util.md5("errada123"));

        Assert.assertNull(usuarioLogado);
    }
}
