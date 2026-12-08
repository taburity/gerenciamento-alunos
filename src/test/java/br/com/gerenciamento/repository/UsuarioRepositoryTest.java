package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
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
    public void findByEmail() {
        Usuario u = new Usuario();
        u.setEmail("busca@email.com");
        u.setUser("userbusca");
        u.setSenha("123456");
        this.usuarioRepository.save(u);

        Usuario encontrado = this.usuarioRepository.findByEmail("busca@email.com");
        Assert.assertNotNull(encontrado);
        Assert.assertTrue(encontrado.getEmail().equals("busca@email.com"));

        Usuario inexistente = this.usuarioRepository.findByEmail("inexistente@email.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void saveUsuario() {
        Usuario u = new Usuario();
        u.setEmail("save@email.com");
        u.setUser("usersave");
        u.setSenha("123456");
        Usuario salvo = this.usuarioRepository.save(u);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void findAllUsuarios() {
        Usuario u = new Usuario();
        u.setEmail("all@email.com");
        u.setUser("userall");
        u.setSenha("123456");
        this.usuarioRepository.save(u);

        Assert.assertFalse(this.usuarioRepository.findAll().isEmpty());
    }

    @Test
    public void deleteUsuario() {
        Usuario u = new Usuario();
        u.setEmail("delete@email.com");
        u.setUser("userdelete");
        u.setSenha("123456");
        this.usuarioRepository.save(u);

        this.usuarioRepository.delete(u);
        Assert.assertNull(this.usuarioRepository.findByEmail("delete@email.com"));
    }
}