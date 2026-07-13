package br.com.gerenciamento.service;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("José");
        usuario.setEmail("jose123@gmail.com");
        usuario.setSenha("11223344");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuario2 = new Usuario();
        usuario2.setUser("José Luis");
        usuario2.setEmail("jose123@gmail.com");
        usuario2.setSenha("55667788");
        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);});
    }

    @Test
    public void salvarUsuarioComSenhaCriptografada() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Lula");
        usuario.setEmail("lula123@gmail.com");
        usuario.setSenha("11223344");
        this.serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotEquals("11223344", usuario.getSenha());
    }

    @Test
    public void loginUserComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Bolsonaro");
        usuario.setEmail("bolsonaro123@gmail.com");
        usuario.setSenha("55667788");
        this.serviceUsuario.salvarUsuario(usuario);
        Usuario logado = this.serviceUsuario.loginUser("Bolsonaro", Util.md5("55667788"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginUserComCredenciaisInvalidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Dilma");
        usuario.setEmail("dilma123@gmail.com");
        usuario.setSenha("123321");
        this.serviceUsuario.salvarUsuario(usuario);
        Usuario logado = this.serviceUsuario.loginUser("Dilma", Util.md5("senhaerrada"));
        Assert.assertNull(logado);
    }
}
