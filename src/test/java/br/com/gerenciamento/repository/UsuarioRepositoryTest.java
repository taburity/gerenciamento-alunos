package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

  @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUser("Admin");
        usuario.setEmail("admin@repo.com");
        usuario.setSenha("123456");

        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setUser("Buscar");
        usuario.setEmail("buscar@repo.com");
        usuario.setSenha("123456");

        Usuario salvo = usuarioRepository.save(usuario);

        Optional<Usuario> encontrado = usuarioRepository.findById(salvo.getId());

        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("buscar@repo.com", encontrado.get().getEmail());
    }

    @Test
    public void buscarUsuarioPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setUser("Email");
        usuario.setEmail("email@repo.com");
        usuario.setSenha("123456");

        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("email@repo.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("Email", encontrado.getUser());
    }

    @Test
    public void buscarTodosUsuarios() {
        Usuario usuario1 = new Usuario();
        usuario1.setUser("U1");
        usuario1.setEmail("u1@repo.com");
        usuario1.setSenha("123456");

        Usuario usuario2 = new Usuario();
        usuario2.setUser("U2");
        usuario2.setEmail("u2@repo.com");
        usuario2.setSenha("654321");

        usuarioRepository.save(usuario1);
        usuarioRepository.save(usuario2);

        List<Usuario> usuarios = usuarioRepository.findAll();

        Assert.assertTrue(usuarios.size() >= 2);
    }
}
