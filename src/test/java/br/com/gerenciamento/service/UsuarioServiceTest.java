package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import org.junit.*;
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
    public void deveSalvarUsuarioComSenhaCriptografada() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("testezinho@gmail.com");
        usuario.setUser("usarioTeste");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());

        Assert.assertNotEquals("123456", usuario.getSenha());
    }

    @Test
    public void naoDeveSalvarUsuarioComEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("testeduplicado@gmail.com");
        usuario1.setUser("user1");
        usuario1.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("testeduplicado@gmail.com");
        usuario2.setUser("user2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void deveLogarUsuarioCorretamente() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@gmail.com");
        usuario.setUser("userTeste");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        //o metodo loginUser so busca, ele nao criptografa
        //quem criptografa antes de chamar é o Controller.
        //mas para testar o service "puro", passei a senha criptografada que esta no banco.
        String senhaCriptografada = Util.md5("senha123");
        Usuario usuarioLogado = serviceUsuario.loginUser("userTeste", senhaCriptografada);

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("login@gmail.com", usuarioLogado.getEmail());
    }

    @Test
    public void naoDeveLogarComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("errado@gmail.com");
        usuario.setUser("userErrado");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        String senhaErradaCriptografada = Util.md5("senhaErrada");
        Usuario usuarioLogado = serviceUsuario.loginUser("userErrado", senhaErradaCriptografada);

        Assert.assertNull(usuarioLogado);
    }
}
