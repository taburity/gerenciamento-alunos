package br.com.gerenciamento.repository;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void buscarLogin(){
        Usuario usuario = new Usuario();
        usuario.setUser("Caça Rato");
        usuario.setEmail("cacaratocr7@gmail.com");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);
        Assert.assertNotNull(this.usuarioRepository.buscarLogin("Caça Rato", "senha123"));

    }

    @Test
    public void buscarLoginComCredenciaisInvalidas(){
        Usuario usuario = new Usuario();
        usuario.setUser("Yuri Alberto");
        usuario.setEmail("Yurigoat@gmail.com");
        usuario.setSenha("vaicorinthians");
        this.usuarioRepository.save(usuario);
        Assert.assertNull(this.usuarioRepository.buscarLogin("Yuri Alberto", "senhaerrada"));

    }

    @Test
    public void findByEmail(){
        Usuario usuario = new Usuario();
        usuario.setUser("Ronaldo Fenômeno");
        usuario.setEmail("ronaldo.fenomeno@gmail.com");
        usuario.setSenha("vaicorinthians");
        this.usuarioRepository.save(usuario);
        Assert.assertNotNull(this.usuarioRepository.findByEmail("ronaldo.fenomeno@gmail.com"));
    }

    @Test
    public void findByEmailInexistente(){
        Assert.assertNull(this.usuarioRepository.findByEmail("email.inexistente@gmail.com"));
    }
}
