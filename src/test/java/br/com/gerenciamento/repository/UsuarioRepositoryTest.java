package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.*;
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
    private UsuarioRepository repository;

    private Usuario criarUsuario(String email) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser("testeRepo");
        usuario.setSenha("123456");
        return repository.save(usuario);
    }

    @Test
    public void buscarPorEmail() {
        Usuario usuario = criarUsuario("repository@teste.com");
        Usuario retorno = repository.findByEmail(usuario.getEmail());

        Assert.assertNotNull(retorno);
        Assert.assertEquals(usuario.getId(), retorno.getId());
        Assert.assertNull(repository.findByEmail("inexistente@teste.com"));
    }

    @Test
    public void buscarLoginValido() {
        Usuario usuario = criarUsuario("login@teste.com");
        Usuario retorno = repository.buscarLogin("testeRepo", "123456");
        Assert.assertNotNull(retorno);
        Assert.assertEquals(usuario.getId(), retorno.getId());
    }

    @Test
    public void buscarLoginInvalido() {
        criarUsuario("logininvalido@teste.com");
        Assert.assertNull(repository.buscarLogin("testeRepo", "senhaErrada"));
    }

    @Test
    public void removerUsuario() {
        Usuario usuario = criarUsuario("remover@teste.com");
        repository.deleteById(usuario.getId());
        Assert.assertNull(repository.findByEmail(usuario.getEmail()));
    }
}
