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
    public void salvarUsuarioCriptografado() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@escola.com");
        usuario.setUser("admin_teste");
        usuario.setSenha("123456");

        this.serviceUsuario.salvarUsuario(usuario);


        Assert.assertNotEquals("123456", usuario.getSenha());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario user1 = new Usuario();
        user1.setEmail("email@duplicado.com");
        user1.setUser("usuario1");
        user1.setSenha("senha1");
        this.serviceUsuario.salvarUsuario(user1);

        Usuario user2 = new Usuario();
        user2.setEmail("email@duplicado.com");
        user2.setUser("usuario2");
        user2.setSenha("senha2");


        this.serviceUsuario.salvarUsuario(user2);
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@sucesso.com");
        usuario.setUser("userLogin");
        usuario.setSenha("senhaValida");
        this.serviceUsuario.salvarUsuario(usuario);


        Usuario usuarioLogado = this.serviceUsuario.loginUser("userLogin", Util.md5("senhaValida"));

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("userLogin", usuarioLogado.getUser());
    }

    @Test
    public void loginComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@falha.com");
        usuario.setUser("userFalha");
        usuario.setSenha("senhaCerta");
        this.serviceUsuario.salvarUsuario(usuario);


        Usuario resultado = this.serviceUsuario.loginUser("userFalha", Util.md5("senhaErrada"));

        Assert.assertNull(resultado);
    }
}

