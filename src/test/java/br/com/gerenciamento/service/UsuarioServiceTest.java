package br.com.gerenciamento.service;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void setupBeforeEach() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void cadastrarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("jonh.doe@example.com");
        usuario.setSenha("123456");
        usuario.setUser("jonh_doe");

        Usuario usuarioCriado = this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioSalvo = this.usuarioRepository.findByEmail("jonh.doe@example.com");

        Assert.assertTrue(usuarioSalvo.getId() == usuarioCriado.getId());
        Assert.assertTrue(usuarioSalvo.getUser().equals("jonh_doe"));
    }

    @Test
    public void logarUsuario() throws Exception {
        String senha = "123456";
        String user = "jonh_doe";
        String email = "jonh.doe@example.com";
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setSenha(senha);
        usuario.setUser(user);

        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado = this.serviceUsuario.loginUser(user, Util.md5(senha));

        Assert.assertEquals(usuarioLogado.getEmail(), email);
        Assert.assertEquals(usuarioLogado.getUser(), user);
    }

    @Test
    public void deveLancarErroAoCadastrarEmailExistente() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("jonh.doe@example.com");
        usuario1.setSenha("123456");
        usuario1.setUser("jonh_doe");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("jonh.doe@example.com");
        usuario2.setSenha("789101");
        usuario2.setUser("jonh_doe");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void naoDeveLogarUsuarioComSenhaInvalida() throws Exception {
        String senha = "123456";
        String user = "jonh_doe";
        String email = "jonh.doe@example.com";
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setSenha(senha);
        usuario.setUser(user);

        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioInexistente = this.serviceUsuario.loginUser(user, Util.md5("wrong_password"));
        Assert.assertNull(usuarioInexistente);
    }
}
