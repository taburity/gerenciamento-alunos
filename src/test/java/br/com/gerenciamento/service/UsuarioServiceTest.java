package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Before;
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

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBase() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@email.com");
        usuario1.setUser("usuarioUm");
        usuario1.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@email.com");
        usuario2.setUser("usuarioDois");
        usuario2.setSenha("outraSenha");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioComSucessoECriptografarSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("cadastro@email.com");
        usuario.setUser("novousuario");
        usuario.setSenha("minhaSenha123");

        this.serviceUsuario.salvarUsuario(usuario);

        Usuario salvo = this.usuarioRepository.findByEmail("cadastro@email.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("novousuario", salvo.getUser());
        Assert.assertNotEquals("minhaSenha123", salvo.getSenha());
        Assert.assertEquals(Util.md5("minhaSenha123"), salvo.getSenha());
    }

    @Test
    public void loginUsuarioComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("carlosdev");
        usuario.setSenha("segredo123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("carlosdev", Util.md5("segredo123"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("login@email.com", logado.getEmail());
        Assert.assertEquals("carlosdev", logado.getUser());
    }

    @Test
    public void loginUsuarioComCredenciaisInvalidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("invalido@email.com");
        usuario.setUser("anaclara");
        usuario.setSenha("correta123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario resultado = this.serviceUsuario.loginUser("anaclara", Util.md5("senhaErrada"));
        Assert.assertNull(resultado);
    }
}

