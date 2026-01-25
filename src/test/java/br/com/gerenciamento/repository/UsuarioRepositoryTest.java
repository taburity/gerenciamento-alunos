package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void buscarUsuarioPorEmailValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");
        usuario.setUser("usuarioTeste");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario retorno = this.usuarioRepository.findByEmail("teste@email.com");

        Assert.assertNotNull("O usuário deveria ter sido encontrado", retorno);
        Assert.assertEquals("teste@email.com", retorno.getEmail());
        Assert.assertEquals("usuarioTeste", retorno.getUser());
    }

    @Test
    public void buscarUsuarioPorEmailInexistente() {
        Usuario retorno = this.usuarioRepository.findByEmail("email@naoexiste.com");

        Assert.assertNull("A busca deve retornar null para e-mail inexistente", retorno);
    }

    @Test
    public void buscarLoginComCredenciaisCorretas() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setUser("admin");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario retorno = this.usuarioRepository.buscarLogin("admin", "senha123");

        Assert.assertNotNull("Login deveria ter retornado um usuário", retorno);
        Assert.assertEquals("admin", retorno.getUser());
        Assert.assertEquals("login@teste.com", retorno.getEmail());
    }

    @Test
    public void buscarLoginComSenhaIncorreta() {
        Usuario usuario = new Usuario();
        usuario.setEmail("hacker@teste.com");
        usuario.setUser("hacker");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario retorno = this.usuarioRepository.buscarLogin("hacker", "senhaErrada");

        Assert.assertNull("Login não deve ocorrer com senha incorreta", retorno);
    }

    @Test
    public void buscarLoginComUsuarioIncorreto() {
        Usuario usuario = new Usuario();
        usuario.setUser("maria");
        usuario.setSenha("abc");
        usuario.setEmail("maria@teste.com");
        this.usuarioRepository.save(usuario);

        Usuario retorno = this.usuarioRepository.buscarLogin("joao", "abc");

        Assert.assertNull("Login não deve ocorrer com usuário incorreto", retorno);
    }
}