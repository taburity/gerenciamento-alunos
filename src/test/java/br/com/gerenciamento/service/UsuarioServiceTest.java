package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("teste@email.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("teste@email.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioComSucessoECriptografarSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("joao@email.com");
        usuario.setUser("joaosilva");
        usuario.setSenha("minhasenha");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
        Assert.assertEquals(Util.md5("minhasenha"), usuario.getSenha());
    }

    @Test
    public void loginUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("maria@email.com");
        usuario.setUser("mariana");
        usuario.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = this.serviceUsuario.loginUser("mariana", Util.md5("senha123"));

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("mariana", usuarioLogado.getUser());
    }

    @Test
    public void loginUsuarioComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("carlos@email.com");
        usuario.setUser("carlos");
        usuario.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = this.serviceUsuario.loginUser("carlos", Util.md5("senhaErrada"));

        Assert.assertNull(usuarioLogado);
    }
}