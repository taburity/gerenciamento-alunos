package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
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
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUser("repoUser");
        usuario.setEmail("repo@email.com");
        usuario.setSenha("123456");

        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void buscarPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setUser("emailUser");
        usuario.setEmail("busca@email.com");
        usuario.setSenha("123456");

        usuarioRepository.save(usuario);

        Usuario encontrado =
                usuarioRepository.findByEmail("busca@email.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("busca@email.com", encontrado.getEmail());
    }

    @Test
    public void buscarLoginValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginRepo");
        usuario.setEmail("loginrepo@email.com");
        usuario.setSenha(Util.md5("123456"));

        usuarioRepository.save(usuario);

        Usuario logado =
                usuarioRepository.buscarLogin("loginRepo", Util.md5("123456"));

        Assert.assertNotNull(logado);
        Assert.assertEquals("loginRepo", logado.getUser());
    }

    @Test
    public void buscarLoginInvalido() throws Exception {
        Usuario logado =
                usuarioRepository.buscarLogin("naoExiste", Util.md5("senhaErrada"));

        Assert.assertNull(logado);
    }
    
}
