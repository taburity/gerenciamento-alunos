package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void deveSalvarUsuario() {
        Usuario u = new Usuario();
        u.setUser("repoUser");
        u.setEmail("repo@test.com");
        u.setSenha("123");

        usuarioRepository.save(u);

        Usuario encontrado = usuarioRepository.findByEmail("repo@test.com");
        Assert.assertNotNull(encontrado);
    }

    @Test
    public void deveBuscarPorEmail() {
        Usuario u = new Usuario();
        u.setUser("emailUser");
        u.setEmail("email2@test.com");
        u.setSenha("123");

        usuarioRepository.save(u);

        Assert.assertNotNull(usuarioRepository.findByEmail("email2@test.com"));
    }

    @Test
    public void deveBuscarLogin() {
        Usuario u = new Usuario();
        u.setUser("loginRepo");
        u.setEmail("l@test.com");
        u.setSenha("123");

        usuarioRepository.save(u);

        Usuario logado = usuarioRepository.buscarLogin("loginRepo", "123");
        Assert.assertNotNull(logado);
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario logado = usuarioRepository.buscarLogin("x", "y");
        Assert.assertNull(logado);
    }
}
