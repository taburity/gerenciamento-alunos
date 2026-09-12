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
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo_login@email.com");
        usuario.setUser("userRepoLogin");
        usuario.setSenha("hashSenha123");
        usuarioRepository.save(usuario);

        Usuario foundUser = usuarioRepository.buscarLogin("userRepoLogin", "hashSenha123");
        Assert.assertNotNull(foundUser);
        Assert.assertEquals("userRepoLogin", foundUser.getUser());
        Assert.assertEquals("repo_login@email.com", foundUser.getEmail());
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo_find@email.com");
        usuario.setUser("userRepoFind");
        usuario.setSenha("senha321");
        usuarioRepository.save(usuario);

        Usuario foundUser = usuarioRepository.findByEmail("repo_find@email.com");
        Assert.assertNotNull(foundUser);
        Assert.assertEquals("userRepoFind", foundUser.getUser());
    }

    @Test
    public void findByEmailInexistente() {
        Usuario foundUser = usuarioRepository.findByEmail("email_inexistente@email.com");
        Assert.assertNull(foundUser);
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario foundUser = usuarioRepository.buscarLogin("invalidoUser", "invalidoSenha");
        Assert.assertNull(foundUser);
    }
}
