package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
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

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("laissa@teste.com");
        usuario.setUser("laissa");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario login = serviceUsuario.loginUser("laissa",
                br.com.gerenciamento.util.Util.md5("senha123"));
        Assert.assertNotNull(login);
    }

    @Test
    public void salvarUsuarioEmailDuplicadoLancaExcecao() throws Exception {
        Usuario u1 = new Usuario();
        u1.setEmail("duplicado@teste.com");
        u1.setUser("user1");
        u1.setSenha("senha123");
        serviceUsuario.salvarUsuario(u1);

        Usuario u2 = new Usuario();
        u2.setEmail("duplicado@teste.com");
        u2.setUser("user2");
        u2.setSenha("outrasenha");

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(u2);
        });
    }

    @Test
    public void loginInvalidoRetornaNull() throws Exception {
        Usuario login = serviceUsuario.loginUser("usuarioinexistente",
                br.com.gerenciamento.util.Util.md5("senhaerrada"));
        Assert.assertNull(login);
    }

    @Test
    public void salvarEFazerLoginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste2@teste.com");
        usuario.setUser("teste2");
        usuario.setSenha("minhasenha");
        serviceUsuario.salvarUsuario(usuario);

        Usuario resultado = serviceUsuario.loginUser("teste2",
                br.com.gerenciamento.util.Util.md5("minhasenha"));
        Assert.assertNotNull(resultado);
        Assert.assertEquals("teste2@teste.com", resultado.getEmail());
    }
}