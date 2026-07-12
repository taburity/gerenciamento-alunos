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
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login_repo@email.com");
        usuario.setUser("userRepo");
        usuario.setSenha("senhaRepo123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("userRepo", "senhaRepo123");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("login_repo@email.com", encontrado.getEmail());
    }

    @Test
    public void buscarLoginComCredenciaisInvalidasRetornaNulo() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login_falso@email.com");
        usuario.setUser("userReal");
        usuario.setSenha("senhaReal");
        this.usuarioRepository.save(usuario);

        Usuario naoEncontrado = this.usuarioRepository.buscarLogin("userReal", "senhaErrada");
        Assert.assertNull(naoEncontrado);
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("busca_email@email.com");
        usuario.setUser("userBusca");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("busca_email@email.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userBusca", encontrado.getUser());
    }

    @Test
    public void findByEmailInexistenteRetornaNulo() {
        Usuario encontrado = this.usuarioRepository.findByEmail("nao_existe@email.com");
        Assert.assertNull(encontrado);
    }
}