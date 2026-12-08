package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import jakarta.validation.ConstraintViolationException;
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
    public void limparBanco() {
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
        usuario2.setSenha("senha456");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioComSucessoECriptografiaSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("novo@email.com");
        usuario.setUser("joaosilva");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario salvo = this.usuarioRepository.findByEmail("novo@email.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("joaosilva", salvo.getUser());
        Assert.assertEquals(Util.md5("minhasenha"), salvo.getSenha());
    }

    @Test
    public void loginUsuarioComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("mariauser");
        usuario.setSenha("segredo123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("mariauser", Util.md5("segredo123"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("login@email.com", logado.getEmail());
    }

    @Test
    public void salvarUsuarioComUsernameInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("invalido@email.com");
        usuario.setUser("ab");
        usuario.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }
}