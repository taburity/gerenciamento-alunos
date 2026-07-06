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
    public void buscarLogin() {

        Usuario usuario = new Usuario();
        usuario.setUser("pedro");
        usuario.setEmail("pedro@email.com");
        usuario.setSenha("123456");

        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin("pedro", "123456");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("pedro", resultado.getUser());
    }

    @Test
    public void findByEmail() {

        Usuario usuario = new Usuario();
        usuario.setUser("joao");
        usuario.setEmail("joao@email.com");
        usuario.setSenha("123456");

        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.findByEmail("joao@email.com");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("joao@email.com", resultado.getEmail());
    }

    @Test
    public void salvarUsuario() {

        Usuario usuario = new Usuario();
        usuario.setUser("maria");
        usuario.setEmail("maria@email.com");
        usuario.setSenha("123456");

        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarEmailInexistente() {

        Usuario resultado = usuarioRepository.findByEmail("naoexiste@email.com");

        Assert.assertNull(resultado);
    }

}
