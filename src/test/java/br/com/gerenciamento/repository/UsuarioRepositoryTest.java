package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBanco() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void findByEmailExistenteEInexistente() {
        Usuario usuario = new Usuario();
        usuario.setEmail("ana.paula@email.com");
        usuario.setUser("anapaula");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("ana.paula@email.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("anapaula", encontrado.getUser());
        Assert.assertEquals("ana.paula@email.com", encontrado.getEmail());

        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@email.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginValidoEInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("pedro@email.com");
        usuario.setUser("pedrouser");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario loginSucesso = this.usuarioRepository.buscarLogin("pedrouser", "123456");
        Assert.assertNotNull(loginSucesso);
        Assert.assertEquals("pedro@email.com", loginSucesso.getEmail());

        Usuario loginFalha = this.usuarioRepository.buscarLogin("pedrouser", "senhaerrada");
        Assert.assertNull(loginFalha);
    }

    @Test
    public void listarTodosUsuarios() {
        Usuario u1 = new Usuario();
        u1.setEmail("u1@email.com");
        u1.setUser("usuario1");
        u1.setSenha("123");
        this.usuarioRepository.save(u1);

        Usuario u2 = new Usuario();
        u2.setEmail("u2@email.com");
        u2.setUser("usuario2");
        u2.setSenha("456");
        this.usuarioRepository.save(u2);

        List<Usuario> todos = this.usuarioRepository.findAll();
        Assert.assertEquals(2, todos.size());
    }

    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("remover@email.com");
        usuario.setUser("removeruser");
        usuario.setSenha("123");
        Usuario salvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(salvo.getId());
        Assert.assertNull(this.usuarioRepository.findByEmail("remover@email.com"));
    }
}