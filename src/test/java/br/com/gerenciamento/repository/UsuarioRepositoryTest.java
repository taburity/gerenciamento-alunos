package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    @Transactional
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("busca.repo@email.com");
        usuario.setUser("buscarepo");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("busca.repo@email.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("busca.repo@email.com", encontrado.getEmail());
        Assert.assertEquals("buscarepo", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("inexistente.repo@email.com");
        Assert.assertNull(inexistente);
    }

    @Test
    @Transactional
    public void buscarLoginValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.repo@email.com");
        usuario.setUser("loginrepo");
        usuario.setSenha("senhaHash123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("loginrepo", "senhaHash123");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getId(), encontrado.getId());
        Assert.assertEquals("login.repo@email.com", encontrado.getEmail());
    }

    @Test
    @Transactional
    public void buscarLoginInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.falha@email.com");
        usuario.setUser("loginfalha");
        usuario.setSenha("senhaCerta");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("loginfalha", "senhaErrada");

        Assert.assertNull(encontrado);
    }

    @Test
    @Transactional
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar.repo@email.com");
        usuario.setUser("deletarrepo");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Long id = usuario.getId();
        Assert.assertTrue(this.usuarioRepository.findById(id).isPresent());

        this.usuarioRepository.deleteById(id);

        Assert.assertFalse(this.usuarioRepository.findById(id).isPresent());
    }
}
