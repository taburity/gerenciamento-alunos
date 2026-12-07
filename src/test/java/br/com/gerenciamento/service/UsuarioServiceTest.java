package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.UUID;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    //TESTE 1: Verifica se impede e-mails duplicados
    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {

        Usuario usuario1 = new Usuario();
        usuario1.setEmail("teste" + UUID.randomUUID() + "@email.com");
        usuario1.setUser("usuarioTeste");
        usuario1.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail(usuario1.getEmail());
        usuario2.setUser("usuarioTeste2");
        usuario2.setSenha("123456");

        Assert.assertThrows(EmailExistsException.class,
            () -> serviceUsuario.salvarUsuario(usuario2)
        );
    }

    //TESTE 2: Verifica se salva o usuário e criptografa a senha
    @Test
    public void salvarUsuarioComSucesso() throws Exception {

        Usuario usuario = new Usuario();
        usuario.setEmail("novo" + UUID.randomUUID() + "@email.com");
        usuario.setUser("usuarioNovo");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioSalvo =
            usuarioRepository.findByEmail(usuario.getEmail());

        Assert.assertNotNull(usuarioSalvo);

        Assert.assertEquals(usuario.getEmail(), usuarioSalvo.getEmail());

        Assert.assertNotEquals("123456", usuarioSalvo.getSenha());
    }

    //TESTE 3: Verifica se o login funciona corretamente
    @Test
    public void loginUsuarioComSucesso() throws Exception {

        Usuario usuario = new Usuario();
        usuario.setEmail("login" + UUID.randomUUID() + "@email.com");
        usuario.setUser("usuarioLogin");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        String senhaCriptografada = Util.md5("123456");

        Usuario usuarioLogado = serviceUsuario.loginUser(
            "usuarioLogin",
            senhaCriptografada
        );

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("usuarioLogin", usuarioLogado.getUser());
    }

    // TESTE 4: Verifica login com usuário inexistente
    @Test
    public void loginUsuarioInexistente() {

        Usuario usuarioLogado = serviceUsuario.loginUser(
            "usuarioInexistente",
            "senhaErrada"
        );

        Assert.assertNull(usuarioLogado);
    }
}