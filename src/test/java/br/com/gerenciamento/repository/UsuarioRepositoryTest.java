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
        usuario.setEmail("email@teste.com");
        usuario.setUser("userEmail");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("email@teste.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userEmail", encontrado.getUser());
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setUser("userLogin");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.buscarLogin("userLogin", "123456");
        Assert.assertNotNull(encontrado);
    }

    @Test
    public void buscarLoginFalha() {
        Usuario encontrado = usuarioRepository.buscarLogin("usuarioInexistente", "senhaErrada");
        Assert.assertNull(encontrado);
    }

    @Test
    public void saveUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("save@teste.com");
        usuario.setUser("userSave");
        usuario.setSenha("123");

        Usuario salvo = usuarioRepository.save(usuario);
        Assert.assertNotNull(salvo.getId());
    }
}