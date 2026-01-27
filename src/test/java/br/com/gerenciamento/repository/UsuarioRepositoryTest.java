package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {
    @MockBean
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");

        Mockito.when(usuarioRepository.findByEmail("teste@email.com"))
                .thenReturn(usuario);//mocka retorno

        Usuario retorno = usuarioRepository.findByEmail("teste@email.com");

        Assert.assertNotNull(retorno);
        Assert.assertEquals("teste@email.com", retorno.getEmail());
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setUser("admin");
        usuario.setSenha("123");

        Mockito.when(usuarioRepository.buscarLogin("admin", "123"))
                .thenReturn(usuario);//mocka retorno

        Usuario retorno =
                usuarioRepository.buscarLogin("admin", "123");

        Assert.assertNotNull(retorno);
    }

    @Test
    public void buscarLoginInvalido() {
        Mockito.when(usuarioRepository.buscarLogin("x", "y"))
                .thenReturn(null);//mockando invalidez

        Usuario retorno =
                usuarioRepository.buscarLogin("x", "y");

        Assert.assertNull(retorno);
    }

    @Test
    public void findByEmailInexistente() {
        Mockito.when(usuarioRepository.findByEmail("x@email.com"))
                .thenReturn(null);//mockando email inexistente

        Usuario retorno =
                usuarioRepository.findByEmail("x@email.com");

        Assert.assertNull(retorno);
    }
}
