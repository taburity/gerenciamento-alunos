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
        usuario.setEmail("teste@escola.com");
        usuario.setUser("admin");
        usuario.setSenha("12345");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("teste@escola.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("admin", encontrado.getUser());
    }

    @Test
    public void buscarLoginSucesso() {
        Usuario usuario = new Usuario();
        usuario.setUser("usuarioLogin");
        usuario.setSenha("senhaSegura");
        usuario.setEmail("login@teste.com");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("usuarioLogin", "senhaSegura");
        Assert.assertNotNull(logado);
    }

    @Test
    public void buscarLoginFalha() {
        Usuario logado = this.usuarioRepository.buscarLogin("inexistente", "erro");
        Assert.assertNull(logado);
    }

    @Test
    public void findByEmailInexistente() {
        Usuario usuario = this.usuarioRepository.findByEmail("nao_existe@email.com");
        Assert.assertNull(usuario);
    }
}