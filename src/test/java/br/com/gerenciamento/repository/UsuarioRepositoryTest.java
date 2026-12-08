package br.com.gerenciamento.repository;

import java.util.Optional;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("ana@email.com");
        usuario.setUser("anasilva");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = this.usuarioRepository.findByEmail("ana@email.com");
        Assert.assertNotNull(usuarioEncontrado);
        Assert.assertEquals("ana@email.com", usuarioEncontrado.getEmail());
        Assert.assertEquals("anasilva", usuarioEncontrado.getUser());

        Usuario usuarioInexistente = this.usuarioRepository.findByEmail("naoexiste@email.com");
        Assert.assertNull(usuarioInexistente);
    }

    @Test
    public void buscarLoginComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("bruno@email.com");
        usuario.setUser("brunolima");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = this.usuarioRepository.buscarLogin("brunolima", "senha123");
        Assert.assertNotNull(usuarioEncontrado);
        Assert.assertEquals("brunolima", usuarioEncontrado.getUser());
    }

    @Test
    public void buscarLoginComSenhaIncorreta() {
        Usuario usuario = new Usuario();
        usuario.setEmail("carla@email.com");
        usuario.setUser("carla123");
        usuario.setSenha("segredo");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("carla123", "senhaErrada");
        Assert.assertNull(resultado);
    }

    @Test
    public void deletarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setEmail("daniel@email.com");
        usuario.setUser("daniel");
        usuario.setSenha("abc123");
        Usuario usuarioSalvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(usuarioSalvo.getId());

        Optional<Usuario> resultado = this.usuarioRepository.findById(usuarioSalvo.getId());
        Assert.assertTrue(resultado.isEmpty());
    }
}