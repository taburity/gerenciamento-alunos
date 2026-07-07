package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setId(20L);
        usuario.setEmail("repo@gmail.com");
        usuario.setUser("admin_repo");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario userLogado = this.usuarioRepository.buscarLogin("admin_repo", "senha123");

        Assert.assertNotNull(userLogado);
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setId(21L);
        usuario.setEmail("busca@gmail.com");
        usuario.setUser("user_busca");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario userEncontrado = this.usuarioRepository.findByEmail("busca@gmail.com");
        Assert.assertNotNull(userEncontrado);
    }

    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setId(22L);
        usuario.setEmail("salvo@gmail.com");
        usuario.setUser("user_salvo");
        usuario.setSenha("7890");
        
        Usuario salvo = this.usuarioRepository.save(usuario);
   
        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setId(23L);
        usuario.setEmail("delete@gmail.com");
        usuario.setUser("user_delete");
        usuario.setSenha("0000");
        this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(23L);
        
        Assert.assertNull(this.usuarioRepository.findByEmail("delete@teste.com"));
    }
}
