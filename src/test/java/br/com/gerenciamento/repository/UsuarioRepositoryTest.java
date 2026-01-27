package br.com.gerenciamento.repository;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

import jakarta.transaction.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void testFindByEmail() {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardão");
        usuario.setEmail("ricardao@gmail.com");
        usuario.setSenha("12345");

        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.findByEmail("ricardao@gmail.com");

        Assert.assertEquals(usuario.getEmail(), resultado.getEmail());
    }

    @Test
    public void testFindByEmailInexistente() {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardão");
        usuario.setEmail("ricardao@gmail.com");
        usuario.setSenha("12345");

        usuarioRepository.save(usuario);

        Assert.assertNull(
            usuarioRepository.findByEmail("emailInexistente@gmail.com")
        );
    }
    
    @Test
    public void testBuscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardão");
        usuario.setEmail("ricardao@gmail.com");
        usuario.setSenha("12345");
        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin("Ricardão", "12345");

        Assert.assertEquals(usuario.getId(), resultado.getId());
    }

    @Test
    public void testBuscarLoginComUsuarioInexistente() {
        Usuario usuario = new Usuario();
        usuario.setUser("Ricardão");
        usuario.setEmail("ricardao@gmail.com");
        usuario.setSenha("12345");
        usuarioRepository.save(usuario);

        Assert.assertNull(
            usuarioRepository.buscarLogin("Ricardinho", "12345")
        );
    }

}
