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
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuario() {
        Usuario user = new Usuario();
        user.setEmail("teste@gmail.com");
        user.setUser("user");
        user.setSenha("123456");

        Usuario salvo = usuarioRepository.save(user);
        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void acharPorEmail() {
        Usuario user = new Usuario();
        user.setEmail("email@teste.com");
        user.setUser("user");
        user.setSenha("123");
        usuarioRepository.save(user);

        Usuario encontrado = usuarioRepository.findByEmail("email@teste.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("user", encontrado.getUser());
    }

    @Test
    public void buscarLogin() {
        Usuario user = new Usuario();
        user.setEmail("login@teste.com");
        user.setUser("user");
        user.setSenha("123");
        usuarioRepository.save(user);

        Usuario logado = usuarioRepository.buscarLogin("user", "123");
        Assert.assertNotNull(logado);
    }

    @Test
    public void buscarLoginFalha() {
        Usuario naoExiste = usuarioRepository.buscarLogin("inexistente", "senhaerrada");
        Assert.assertNull(naoExiste);
    }
}