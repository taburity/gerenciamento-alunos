package br.com.gerenciamento.service;

import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.junit.*;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;

import jakarta.transaction.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void testSalvarUsuarioValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardo");
        usuario.setEmail("ricardo@gmail.com");
        usuario.setSenha("12345");

        serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = serviceUsuario.loginUser(usuario.getUser(), usuario.getSenha());

        Assert.assertEquals(usuario.getUser(), usuarioLogado.getUser());
    }

    @Test
    public void testSalvarUsuarioComEmailJaCadastrado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUser("Ricardão");
        usuario1.setEmail("ricardo@gmail.com");
        usuario1.setSenha("12345");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setUser("Ricardinho");
        usuario2.setEmail("ricardo@gmail.com");
        usuario2.setSenha("123456");
        
        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void testLoginComSenhaErrada() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardão");
        usuario.setEmail("ricardao@gmail.com");
        usuario.setSenha("12345");
        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNull(serviceUsuario.loginUser("Ricardão", "senhaIncorreta"));
    }

    @Test
    public void testLoginComUsuarioInexistente() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardão");
        usuario.setEmail("ricardao@gmail.com");
        usuario.setSenha("12345");
        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNull(serviceUsuario.loginUser("Ricardinho", "12345"));
    }
}
