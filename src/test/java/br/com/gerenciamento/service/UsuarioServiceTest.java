package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import jakarta.validation.ConstraintViolationException;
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
        usuario1.setEmail("duplicado@teste.com");
        usuario1.setUser("userdup1");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@teste.com");
        usuario2.setUser("userdup2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioCriptografaSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("cripto@teste.com");
        usuario.setUser("usercripto");
        usuario.setSenha("senhaSegura");
        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
        Assert.assertNotEquals("senhaSegura", usuario.getSenha());
        Assert.assertEquals(Util.md5("senhaSegura"), usuario.getSenha());
    }

    @Test
    public void loginUserSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("loginok@teste.com");
        usuario.setUser("userloginok");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("userloginok", Util.md5("minhasenha"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("loginok@teste.com", logado.getEmail());
    }

    @Test
    public void salvarUsuarioComNomeCurto() {
        Usuario usuario = new Usuario();
        usuario.setEmail("curto@teste.com");
        usuario.setUser("ab");
        usuario.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }
}