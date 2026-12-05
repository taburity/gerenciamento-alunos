package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository repository;

    private Usuario usuario;

    @Before
    public void setUp(){
        usuario = new Usuario();
        usuario.setUser("Admin");
        usuario.setSenha("admin");
        usuario.setEmail("admin@admin.com");
    }

    @Test
    public void findByEmail() {
        repository.save(usuario);

        var user = repository.findByEmail(usuario.getEmail());
        Assert.assertEquals(usuario.getEmail(), user.getEmail());
    }

    @Test
    public void dontShouldFindByEmail() {
        repository.save(usuario);

        var user = repository.findByEmail("teste@gmail.com");
        Assert.assertEquals(null, user);
    }

    @Test
    public void buscarLogin() {
        repository.save(usuario);

        var user = repository.buscarLogin(usuario.getUser(), usuario.getSenha());
        Assert.assertEquals(usuario.getEmail(), user.getEmail());
    }

    @Test
    public void naoDeveBuscarLogin() {
        repository.save(usuario);

        var user = repository.buscarLogin("kakaroto", "ssj1000");
        Assert.assertEquals(null, user);
    }
}
