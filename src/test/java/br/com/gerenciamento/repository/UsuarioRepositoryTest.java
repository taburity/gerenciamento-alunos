package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import java.util.Optional;
import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setUser("adminstrador");
        usuario.setEmail("administrador@email.com");
        usuario.setSenha("1234");
        usuarioRepository.save(usuario);
        Usuario retorno = usuarioRepository.buscarLogin("adminstrador", "1234");

        Assert.assertNotNull(retorno);
        Assert.assertEquals("adminstrador", retorno.getUser());
    }

    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUser("adminstrador");
        usuario.setEmail("administrador@email.com");
        usuario.setSenha("1234");
        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setUser("bruno");
        usuario.setEmail("bruno@email.com");
        usuario.setSenha("12345");
        usuario = usuarioRepository.save(usuario);
        
        Optional<Usuario> resultado = usuarioRepository.findById(usuario.getId());

        Assert.assertTrue(resultado.isPresent());
        Assert.assertEquals("bruno", resultado.get().getUser());
    }

    @Test
    public void excluirUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUser("exemplo");
        usuario.setEmail("exemplo@email.com");
        usuario.setSenha("exemplo1234567890987654321234567890987654321");
        usuario = usuarioRepository.save(usuario);
        usuarioRepository.delete(usuario);

        Optional<Usuario> resultado = usuarioRepository.findById(usuario.getId());

        Assert.assertFalse(resultado.isPresent());
    }
}