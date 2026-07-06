package br.com.gerenciamento.service;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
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
    public void buscarLogin() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("teste@email.com");
        user.setUser("teste");
        user.setSenha(Util.md5("123"));
        usuarioRepository.save(user);
        Usuario retorno = usuarioRepository.buscarLogin("teste", Util.md5("123"));
        Assert.assertNotNull(retorno);
    }



    @Test
    public void buscarLoginInvalido(){
        Usuario retorno = usuarioRepository.buscarLogin("x", "y");

        Assert.assertNull(retorno);
    }

    @Test
    public void findByEmail(){
        Usuario user = new Usuario();
        user.setEmail("email@email.com");
        user.setSenha("123");

        usuarioRepository.save(user);

        Assert.assertNotNull(usuarioRepository.findByEmail("email@email.com"));
    }

    @Test
    public void salvarUsuario(){
        Usuario user = new Usuario();
        user.setEmail("save@email.com");
        user.setSenha("123");

        usuarioRepository.save(user);

        Assert.assertNotNull(user.getId());
    }

}
