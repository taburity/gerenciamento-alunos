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
    private UsuarioRepository usuarioRepository;

    private Usuario usuario1;
    private Usuario usuario2;

    @Before
    public void setup() {
        // usuário 1
        usuario1 = new Usuario();
        usuario1.setEmail("lucas@example.com");
        usuario1.setUser("lucas");
        usuario1.setSenha("123456");
        usuarioRepository.save(usuario1);

        // usuário 2
        usuario2 = new Usuario();
        usuario2.setEmail("ana@example.com");
        usuario2.setUser("ana");
        usuario2.setSenha("abcdef");
        usuarioRepository.save(usuario2);
    }

    @Test
    public void testSaveAndFindById() {
        Usuario buscado = usuarioRepository.findById(usuario1.getId()).orElse(null);
        Assert.assertNotNull(buscado);
        Assert.assertEquals("lucas", buscado.getUser());
    }

    @Test
    public void testFindByEmail() {
        Usuario buscado = usuarioRepository.findByEmail("ana@example.com");
        Assert.assertNotNull(buscado);
        Assert.assertEquals("ana", buscado.getUser());
    }

    @Test
    public void testBuscarLoginValido() {
        Usuario login = usuarioRepository.buscarLogin("lucas", "123456");
        Assert.assertNotNull(login);
        Assert.assertEquals("lucas@example.com", login.getEmail());
    }

    @Test
    public void testBuscarLoginInvalido() {
        Usuario login = usuarioRepository.buscarLogin("lucas", "senhaErrada");
        Assert.assertNull(login);
    }
}
