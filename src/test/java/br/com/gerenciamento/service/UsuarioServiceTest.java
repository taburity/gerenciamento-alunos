package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    private Usuario usuario;

    @Before
    public void setup() throws Exception {
        usuario = new Usuario();
        usuario.setUser("luizinho");
        usuario.setEmail("luizinho@email.com");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);
    }

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario novo = new Usuario();
        novo.setUser("maria");
        novo.setEmail("maria@email.com");
        novo.setSenha("abcdef");

        serviceUsuario.salvarUsuario(novo);

        Assert.assertNotNull(novo.getId());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioComEmailRepetido() throws Exception {
        Usuario repetido = new Usuario();
        repetido.setUser("luizinho2");
        repetido.setEmail("luizinho@email.com"); // mesmo email do setup
        repetido.setSenha("123456");

        serviceUsuario.salvarUsuario(repetido);
    }

    @Test
    public void loginComSucesso() throws Exception {
        String senhaCriptografada = br.com.gerenciamento.util.Util.md5("123456");
        Usuario logado = serviceUsuario.loginUser("luizinho", senhaCriptografada);

        Assert.assertNotNull(logado);
        Assert.assertEquals("luizinho", logado.getUser());
    }


    @Test
    public void loginInvalido() {
        Usuario logado = serviceUsuario.loginUser("usuarioErrado", "senhaErrada");
        Assert.assertNull(logado);
    }
}
