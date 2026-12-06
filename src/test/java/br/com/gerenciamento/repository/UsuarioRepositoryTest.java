package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario user = new Usuario();
        user.setEmail("repo_teste@email.com");
        user.setUser("userRepo");
        user.setSenha("123456");
        this.usuarioRepository.save(user);

        Usuario encontrado = this.usuarioRepository.findByEmail("repo_teste@email.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userRepo", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@email.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginValido() {
        Usuario user = new Usuario();
        user.setEmail("login_repo@email.com");
        user.setUser("loginRepoUser");
        user.setSenha("senhaRepo");
        this.usuarioRepository.save(user);

        Usuario logado = this.usuarioRepository.buscarLogin("loginRepoUser", "senhaRepo");
        Assert.assertNotNull(logado);
        Assert.assertEquals("login_repo@email.com", logado.getEmail());
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario logado = this.usuarioRepository.buscarLogin("usuarioDesconhecido", "senhaErrada");
        Assert.assertNull(logado);
    }

    @Test
    public void saveAndDeleteUsuario() {
        Usuario user = new Usuario();
        user.setEmail("delete_repo@email.com");
        user.setUser("deleteUser");
        user.setSenha("123456");
        Usuario salvo = this.usuarioRepository.save(user);
        Long id = salvo.getId();

        Assert.assertNotNull(id);
        this.usuarioRepository.deleteById(id);

        Optional<Usuario> removido = this.usuarioRepository.findById(id);
        Assert.assertFalse(removido.isPresent());
    }
}