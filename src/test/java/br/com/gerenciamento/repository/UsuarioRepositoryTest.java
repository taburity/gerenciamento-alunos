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
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setUser("pedro");
        usuario.setId(1L);
        usuario.setEmail("pedro@email.com");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);
        // verifica se encontrou o email informado
        Assert.assertTrue(this.usuarioRepository.findByEmail("pedro@email.com") != null);
    }

    @Test
    public void findByEmailNaoExistente() {
        Usuario usuario = new Usuario();
        usuario.setUser("pedro");
        usuario.setId(1L);
        usuario.setEmail("pedro@email.com");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);
        // verifica se nao encontrou o email informado
        Assert.assertTrue(this.usuarioRepository.findByEmail("joao@email.com") == null);
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setUser("pedro");
        usuario.setId(1L);
        usuario.setEmail("pedro@email.com");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);
        // verifica se encontrou o login informado
        Assert.assertTrue(this.usuarioRepository.buscarLogin("pedro", "123456") != null);
    }

    @Test
    public void buscarLoginNaoExistente() {
        Usuario usuario = new Usuario();
        usuario.setUser("pedro");
        usuario.setId(1L);
        usuario.setEmail("pedro@email.com");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);
        // verifica se não encontrou o login informado
        Assert.assertTrue(this.usuarioRepository.buscarLogin("joao", "123456") == null);
    }

}
