package br.com.gerenciamento.service;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBanco() {
        usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuarioComSucesso() throws Exception {

        Usuario usuario = new Usuario();

        usuario.setEmail("teste@gmail.com");
        usuario.setUser("teste");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
    }


    @Test
    public void senhaDeveSerCriptografada() throws Exception {

        Usuario usuario = new Usuario();

        usuario.setEmail("senha@gmail.com");
        usuario.setUser("usuarioSenha");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotEquals("123456", usuario.getSenha());
    }


    @Test
    public void naoPermiteEmailDuplicado() throws Exception {

        Usuario usuario1 = new Usuario();

        usuario1.setEmail("duplicado@gmail.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario1);


        Usuario usuario2 = new Usuario();

        usuario2.setEmail("duplicado@gmail.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("654321");


        Assert.assertThrows(
                EmailExistsException.class,
                () -> serviceUsuario.salvarUsuario(usuario2)
        );
    }


    @Test
    public void loginUsuario() throws Exception {

        Usuario usuario = new Usuario();

        usuario.setEmail("login@gmail.com");
        usuario.setUser("login");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);


        Usuario retorno =
                serviceUsuario.loginUser(
                        "login",
                        usuario.getSenha()
                );


        Assert.assertNotNull(retorno);
        Assert.assertEquals("login", retorno.getUser());
    }
}