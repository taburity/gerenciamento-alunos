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
    public void buscarLogin() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo@teste.com");
        usuario.setUser("repousuario");
        usuario.setSenha(br.com.gerenciamento.util.Util.md5("senha123"));
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.buscarLogin("repousuario",
                br.com.gerenciamento.util.Util.md5("senha123"));
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("repo@teste.com", encontrado.getEmail());
    }

    @Test
    public void buscarLoginInexistente() {
        Usuario resultado = usuarioRepository.buscarLogin("naoexiste", "senhaerrada");
        Assert.assertNull(resultado);
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("email@repo.com");
        usuario.setUser("emailuser");
        usuario.setSenha("qualquersenha");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("email@repo.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("emailuser", encontrado.getUser());
    }

    @Test
    public void salvarERecuperarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("novo@repo.com");
        usuario.setUser("novousuario");
        usuario.setSenha("senhateste");
        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
        Assert.assertEquals("novo@repo.com", salvo.getEmail());
    }
}