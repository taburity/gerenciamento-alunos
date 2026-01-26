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
        Usuario usuario = new Usuario();
        usuario.setEmail("email@repo.com");
        usuario.setUser("userRepo");
        usuario.setSenha("123");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("email@repo.com");
        Assert.assertEquals("userRepo", encontrado.getUser());
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@repo.com");
        usuario.setUser("loginRepo");
        usuario.setSenha("senhaRepo");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.buscarLogin("loginRepo", "senhaRepo");
        Assert.assertNotNull(encontrado);
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario encontrado = usuarioRepository.buscarLogin("naoExiste", "naoExiste");
        Assert.assertNull(encontrado);
    }

    @Test
    public void findByEmailNaoEncontrado() {
        Usuario encontrado = usuarioRepository.findByEmail("inexistente@email.com");
        Assert.assertNull(encontrado);
    }

}
