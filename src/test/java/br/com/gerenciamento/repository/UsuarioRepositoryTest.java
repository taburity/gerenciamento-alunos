package br.com.gerenciamento.repository;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;
import jakarta.validation.ConstraintViolationException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void setupBeforeEach() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void deveLancarErroQuandoUserInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("jonh.doe@example.com");
        usuario.setUser("j");
        usuario.setSenha("password");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.usuarioRepository.save(usuario);
        });
    }

    @Test
    public void deveLancarErroQuandoEmailInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("wrong_email");
        usuario.setUser("jonh_doe");
        usuario.setSenha("password");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.usuarioRepository.save(usuario);
        });
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("jonh.doe@example.com");
        usuario.setUser("jonh_doe");
        usuario.setSenha("password");
        Usuario usuarioSalvo = this.usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = this.usuarioRepository.findByEmail(usuario.getEmail());

        Assert.assertEquals(usuarioSalvo.getId(), usuarioEncontrado.getId());
        Assert.assertEquals(usuarioSalvo.getUser(), usuarioEncontrado.getUser());
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("jonh.doe@example.com");
        usuario.setUser("jonh_doe");
        usuario.setSenha("password");
        Usuario usuarioSalvo = this.usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = this.usuarioRepository.buscarLogin(
                usuario.getUser(),
                usuario.getSenha());

        Assert.assertEquals(usuarioSalvo.getId(), usuarioEncontrado.getId());
        Assert.assertEquals(usuarioSalvo.getUser(), usuarioEncontrado.getUser());
    }
}
