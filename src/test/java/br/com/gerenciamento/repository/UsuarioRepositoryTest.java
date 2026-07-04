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
    public void buscarLoginSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo_login@ufape.com");
        usuario.setUser("userRepo");
        usuario.setSenha("senhaCripto123"); // No repository testamos o dado como ele persiste
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("userRepo", "senhaCripto123");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("repo_login@ufape.com", resultado.getEmail());
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("repo_errado@ufape.com");
        usuario.setUser("userFalso");
        usuario.setSenha("senhaReal");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("userFalso", "senhaErrada");

        Assert.assertNull(resultado);
    }

    @Test
    public void findByEmailSucesso() {
        Usuario usuario = new Usuario();
        usuario.setEmail("busca_email@ufape.com");
        usuario.setUser("userEmail");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.findByEmail("busca_email@ufape.com");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("userEmail", resultado.getUser());
    }

    @Test
    public void deletarUsuarioRepository() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar_repo@ufape.com");
        usuario.setUser("userDeletar");
        usuario.setSenha("123456");
        Usuario usuarioSalvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(usuarioSalvo.getId());

        Usuario resultado = this.usuarioRepository.findById(usuarioSalvo.getId()).orElse(null);
        Assert.assertNull(resultado);
    }
}