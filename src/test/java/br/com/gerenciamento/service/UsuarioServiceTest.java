package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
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
    public void salvarUsuarioComEmailDuplicadoLancaExcecao() {
        Usuario user1 = new Usuario();
        user1.setEmail("teste@email.com");
        user1.setUser("usuario1");
        user1.setSenha("senha123");

        Usuario user2 = new Usuario();
        user2.setEmail("teste@email.com"); // Mesmo email do user1
        user2.setUser("usuario2");
        user2.setSenha("senha456");

        try {
            this.serviceUsuario.salvarUsuario(user1);
        } catch (Exception e) {
            Assert.fail("O primeiro cadastro não deveria falhar");
        }

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(user2);
        });
    }

    @Test
    public void salvarUsuarioComSucessoEComSenhaCriptografada() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("sucesso@email.com");
        user.setUser("userSucesso");
        String senhaOriginal = "minhaSenha";
        user.setSenha(senhaOriginal);

        this.serviceUsuario.salvarUsuario(user);

        Assert.assertNotNull(user.getId());
        Assert.assertNotEquals(senhaOriginal, user.getSenha()); // Garante que foi modificada/criptografada
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login@email.com");
        user.setUser("loginValido");
        user.setSenha("123456");
        this.serviceUsuario.salvarUsuario(user);

        Usuario logado = this.serviceUsuario.loginUser("loginValido", user.getSenha());
        Assert.assertNotNull(logado);
        Assert.assertEquals("login@email.com", logado.getEmail());
    }

    @Test
    public void salvarUsuarioComNomeCurtoLancaExcecao() {
        Usuario user = new Usuario();
        user.setEmail("valido@email.com");
        user.setUser("ab"); // Menor que o mínimo de 3 caracteres exigido na model
        user.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(user);
        });
    }
}