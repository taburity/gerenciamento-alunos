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
        usuario.setEmail("encontrado@teste.com");
        usuario.setUser("userrepo1");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("encontrado@teste.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userrepo1", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@teste.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("validologin@teste.com");
        usuario.setUser("uservalid");
        usuario.setSenha("hash123");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("uservalid", "hash123");
        Assert.assertNotNull(resultado);
        Assert.assertEquals("validologin@teste.com", resultado.getEmail());
    }

    @Test
    public void buscarLoginSenhaIncorreta() {
        Usuario usuario = new Usuario();
        usuario.setEmail("senhaincorreta@teste.com");
        usuario.setUser("usersenha");
        usuario.setSenha("hashCorreto");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("usersenha", "hashErrado");
        Assert.assertNull(resultado);
    }

    @Test
    public void deletarUsuarioNoRepositorio() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar@teste.com");
        usuario.setUser("userdel");
        usuario.setSenha("123456");
        Usuario salvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(salvo.getId());
        Assert.assertNull(this.usuarioRepository.findByEmail("deletar@teste.com"));
    }
}