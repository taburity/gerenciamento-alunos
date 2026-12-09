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
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@ufape.edu.br");
        usuario1.setUser("usuario01");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@ufape.edu.br");
        usuario2.setUser("usuario02");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("novo@ufape.edu.br");
        usuario.setUser("novousuario");
        usuario.setSenha("senha123");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
        Assert.assertEquals(Util.md5("senha123"), usuario.getSenha());
    }

    @Test
    public void loginUserComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@ufape.edu.br");
        usuario.setUser("userlogin");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("userlogin", Util.md5("minhasenha"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("login@ufape.edu.br", logado.getEmail());
    }

    @Test
    public void loginUserComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("errologin@ufape.edu.br");
        usuario.setUser("usererro");
        usuario.setSenha("senhacerta");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("usererro", Util.md5("senhaerrada"));
        Assert.assertNull(logado);
    }
}