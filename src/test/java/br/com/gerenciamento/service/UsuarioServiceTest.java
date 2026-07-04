package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setId(1L);
        usuario1.setEmail("teste@gmail.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setEmail("teste@gmail.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioNovoComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(3L);
        usuario.setEmail("novo@teste.com");
        usuario.setUser("usuario_novo");
        usuario.setSenha("senha123");
        
        this.serviceUsuario.salvarUsuario(usuario);
    }

    @Test
    public void loginUserValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setId(4L);
        usuario.setEmail("login@teste.com");
        usuario.setUser("user_login");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario userLogado = this.serviceUsuario.loginUser("user_login", Util.md5("minhasenha"));
        Assert.assertNotNull(userLogado);
    }

    @Test
    public void loginUserInvalido() {
        Usuario userLogado = this.serviceUsuario.loginUser("usuario_fake", "senha_fake");
        Assert.assertNull(userLogado);
    }
}
