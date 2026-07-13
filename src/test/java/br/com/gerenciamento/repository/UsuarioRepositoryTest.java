package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.junit.Before;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBanco() {
        usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuario() {

        Usuario usuario = criarUsuario();

        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }


    @Test
    public void buscarUsuarioPorEmail() {

        Usuario usuario = criarUsuario();

        usuarioRepository.save(usuario);


        Usuario retorno =
                usuarioRepository.findByEmail("teste@gmail.com");


        Assert.assertNotNull(retorno);
        Assert.assertEquals(
                "teste@gmail.com",
                retorno.getEmail()
        );
    }


    @Test
    public void buscarLoginComSucesso() {

        Usuario usuario = criarUsuario();

        usuarioRepository.save(usuario);


        Usuario retorno =
                usuarioRepository.buscarLogin(
                        "teste",
                        "123456"
                );


        Assert.assertNotNull(retorno);
        Assert.assertEquals(
                "teste",
                retorno.getUser()
        );
    }


    @Test
    public void buscarLoginInexistente() {

        Usuario retorno =
                usuarioRepository.buscarLogin(
                        "naoexiste",
                        "senhaerrada"
                );


        Assert.assertNull(retorno);
    }


    private Usuario criarUsuario() {

        Usuario usuario = new Usuario();

        usuario.setEmail("teste@gmail.com");
        usuario.setUser("teste");
        usuario.setSenha("123456");

        return usuario;
    }
}