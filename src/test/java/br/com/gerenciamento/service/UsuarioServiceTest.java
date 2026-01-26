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
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");
        usuario.setUser("usuario1");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioEmailExistente() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("repetido@email.com");
        usuario1.setUser("userA");
        usuario1.setSenha("123");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("repetido@email.com");
        usuario2.setUser("userB");
        usuario2.setSenha("123");
        serviceUsuario.salvarUsuario(usuario2);
    }

    @Test
    public void loginUsuarioSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("loginUser");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("loginUser", Util.md5("senha123"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginUsuarioFalhaSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("erro@email.com");
        usuario.setUser("erroUser");
        usuario.setSenha("senhaCerta");
        serviceUsuario.salvarUsuario(usuario);

        Usuario logado = serviceUsuario.loginUser("erroUser", Util.md5("senhaErrada"));
        Assert.assertNull(logado);
    }

}
