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
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {
    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("dimas@gmail.com");
        usuario.setUser("dimas");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);
        Assert.assertEquals(usuario.getEmail(), usuario.getEmail());
        Assert.assertNotNull(usuario.getSenha());
        Assert.assertNotEquals("123456", usuario.getSenha());
    }
    @Test
    public void salvarUsuarioMesmoEmailShouldThrowException() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("usuario@gmail.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("senha1");

        serviceUsuario.salvarUsuario(usuario1);
        Usuario usuario2 = new Usuario();
        usuario2.setEmail("usuario@gmail.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("senha2");
        Assert.assertThrows(EmailExistsException.class, () -> serviceUsuario.salvarUsuario(usuario2));

    }
    @Test
    public void loginInvalidCredentialssHOULDReturnNull() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("valido@gmail.com");
        usuario.setUser("usuariovalido");
        usuario.setSenha("senha");

        serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = serviceUsuario.loginUser("usuariovalido", "senharrada");
        Assert.assertNull(usuarioLogado);
    }
    @Test
    public void loginUserComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@gmail.com");
        usuario.setUser("testusuario");
        usuario.setSenha("senha123");

        serviceUsuario.salvarUsuario(usuario);

        String senhaCriptografada = Util.md5("senha123");
        Usuario usuarioLogado = serviceUsuario.loginUser("testusuario", senhaCriptografada);

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("testusuario", usuarioLogado.getUser());
        Assert.assertEquals("teste@gmail.com", usuarioLogado.getEmail());
    }
}
