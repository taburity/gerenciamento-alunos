package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Before;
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

    @Before
    public void limparBanco() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("aluno@ufape.edu.br");
        usuario.setUser("gabryel");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("aluno@ufape.edu.br");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("aluno@ufape.edu.br", encontrado.getEmail());
        Assert.assertEquals("gabryel", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("inexistente@ufape.edu.br");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@ufape.edu.br");
        usuario.setUser("usuario1");
        usuario.setSenha("hash123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("usuario1", "hash123");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("login@ufape.edu.br", encontrado.getEmail());
        Assert.assertEquals("usuario1", encontrado.getUser());
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login2@ufape.edu.br");
        usuario.setUser("usuario2");
        usuario.setSenha("hash123");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("usuario2", "senhaErrada");
        Assert.assertNull(resultado);
    }

    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("del@ufape.edu.br");
        usuario.setUser("paraDeletar");
        usuario.setSenha("123456");
        Usuario salvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(salvo.getId());

        Assert.assertNull(this.usuarioRepository.findByEmail("del@ufape.edu.br"));
        Assert.assertTrue(this.usuarioRepository.findById(salvo.getId()).isEmpty());
    }
}
