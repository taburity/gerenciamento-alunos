package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("erik@email.com");
        usuario.setUser("eriknascimento");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = this.usuarioRepository.findByEmail("erik@email.com");
        Assert.assertNotNull(usuarioEncontrado);
        Assert.assertEquals("erik@email.com", usuarioEncontrado.getEmail());
        Assert.assertEquals("eriknascimento", usuarioEncontrado.getUser());

        Usuario usuarioInexistente = this.usuarioRepository.findByEmail("naoexiste@email.com");
        Assert.assertNull(usuarioInexistente);
    }

    @Test
    public void buscarLoginComSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("celio@email.com");
        usuario.setUser("celiopaulino");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = this.usuarioRepository.buscarLogin("celiopaulino", "senha123");
        Assert.assertNotNull(usuarioEncontrado);
        Assert.assertEquals("celiopaulino", usuarioEncontrado.getUser());
    }

    @Test
    public void buscarLoginComSenhaIncorreta() {
        Usuario usuario = new Usuario();
        usuario.setEmail("solange@email.com");
        usuario.setUser("solangemariano");
        usuario.setSenha("segredo");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("solangemariano", "senhaErrada");
        Assert.assertNull(resultado);
    }

    @Test
    public void deletarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setEmail("evelyn@email.com");
        usuario.setUser("evelyn");
        usuario.setSenha("abc123");
        Usuario usuarioSalvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(usuarioSalvo.getId());

        Optional<Usuario> resultado = this.usuarioRepository.findById(usuarioSalvo.getId());
        Assert.assertTrue(resultado.isEmpty());
    }
}