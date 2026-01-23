package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.service.ServiceUsuario;
import jakarta.validation.ConstraintViolationException;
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
    public void salvarUsuarioValido() {
        Usuario usuario = new Usuario();
        usuario.setUser("joao123");
        usuario.setEmail("joao@email.com");
        usuario.setSenha("123456");

        try {
            serviceUsuario.salvarUsuario(usuario);
        } catch (Exception e) {
            Assert.fail("Não deveria lançar exceção para usuário válido");
        }

        Assert.assertNotNull(usuario.getId());
    }

    @Test
    public void naoDeveSalvarEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUser("user1");
        usuario1.setEmail("duplicado@email.com");
        usuario1.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setUser("user2");
        usuario2.setEmail("duplicado@email.com");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void loginUsuarioValido() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginUser");
        usuario.setEmail("login@email.com");
        usuario.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioLogado =
                serviceUsuario.loginUser("loginUser", usuario.getSenha());

        Assert.assertNotNull(usuarioLogado);
        Assert.assertEquals("loginUser", usuarioLogado.getUser());
    }

    @Test
    public void loginUsuarioInvalido() {
        Usuario usuario = serviceUsuario.loginUser("naoExiste", "senhaErrada");
        Assert.assertNull(usuario);
    }

}
