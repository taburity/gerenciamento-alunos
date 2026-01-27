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
    public void save() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo@email.com");
        usuario.setUser("repoUser");
        usuario.setSenha("123456");
        
        Usuario saved = usuarioRepository.save(usuario);
        Assert.assertNotNull(saved.getId());
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("find@email.com");
        usuario.setUser("findUser");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);

        Usuario found = usuarioRepository.findByEmail("find@email.com");
        Assert.assertNotNull(found);
        Assert.assertEquals("findUser", found.getUser());
    }

    @Test
    public void findLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@email.com");
        usuario.setUser("loginUserRepo");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);

        Usuario found = usuarioRepository.buscarLogin("loginUserRepo", "123456");
        Assert.assertNotNull(found);
        Assert.assertEquals("login@email.com", found.getEmail());
    }

    @Test
    public void findLoginFail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("fail@email.com");
        usuario.setUser("failUser");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);

        Usuario found = usuarioRepository.buscarLogin("failUser", "wrongpass");
        Assert.assertNull(found);
    }
}