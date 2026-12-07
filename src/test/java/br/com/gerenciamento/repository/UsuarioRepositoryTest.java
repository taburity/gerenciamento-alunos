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
    public void contextLoads() {
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("vitor.repo@gmail.com");
        usuario.setUser("vitorRepo");
        usuario.setSenha("555555");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("vitor.repo@gmail.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("vitorRepo", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@gmail.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login.valido@gmail.com");
        usuario.setUser("usuarioLogin");
        usuario.setSenha("888888");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("usuarioLogin", "888888");
        Assert.assertNotNull(logado);
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario logado = this.usuarioRepository.buscarLogin("usuarioQualquer", "senhaErrada");
        Assert.assertNull(logado);
    }

    @Test
    public void salvarEDeletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar@gmail.com");
        usuario.setUser("usuarioDeletar");
        usuario.setSenha("010101");
        this.usuarioRepository.save(usuario);

        this.usuarioRepository.delete(usuario);

        Usuario buscado = this.usuarioRepository.findByEmail("deletar@gmail.com");
        Assert.assertNull(buscado);
    }
}