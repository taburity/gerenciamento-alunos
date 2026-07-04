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
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("teste@ufape.com");
        usuario1.setUser("user1");
        usuario1.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("teste@ufape.com"); // Mesmo e-mail
        usuario2.setUser("user2");
        usuario2.setSenha("outrasenha");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("sucesso@ufape.com");
        usuario.setUser("userSucesso");
        usuario.setSenha("senha123");

        this.serviceUsuario.salvarUsuario(usuario);
        
        Usuario usuarioRetorno = this.serviceUsuario.loginUser("userSucesso", Util.md5("senha123"));
        Assert.assertNotNull(usuarioRetorno);
        Assert.assertEquals("sucesso@ufape.com", usuarioRetorno.getEmail());
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@ufape.com");
        usuario.setUser("usuarioLogin");
        usuario.setSenha("minhaSenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("usuarioLogin", Util.md5("minhaSenha"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("senhaIncorreta@ufape.com");
        usuario.setUser("usuarioErrado");
        usuario.setSenha("senhaCorreta");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("usuarioErrado", Util.md5("senhaIncorreta"));
        Assert.assertNull(logado);
    }
}