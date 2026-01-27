package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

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
        usuario.setSenha("123");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("email@teste.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userEmail", encontrado.getUser());
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setUser("userLoginRepo");
        usuario.setSenha("senhaRepo");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.buscarLogin("userLoginRepo", "senhaRepo");
        Assert.assertNotNull(encontrado);
    }
    
    @Test
    public void buscarLoginFalha() {
        Usuario encontrado = usuarioRepository.buscarLogin("usuarioNaoExiste", "senha");
        Assert.assertNull(encontrado);
    }
    
    @Test
    public void findByEmailNaoEncontrado() {
        Usuario encontrado = usuarioRepository.findByEmail("naoexiste@email.com");
        Assert.assertNull(encontrado);
    }
}