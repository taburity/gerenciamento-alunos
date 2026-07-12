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
    public void salvarUsuario() throws Exception { // OBRIGATÓRIO DA ATIVIDADE #1
        Usuario user1 = new Usuario();
        user1.setEmail("duplicado@email.com");
        user1.setUser("usuario1"); // Corrigido para setUser
        user1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(user1);

        Usuario user2 = new Usuario();
        user2.setEmail("duplicado@email.com");
        user2.setUser("usuario2"); // Corrigido para setUser
        user2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(user2);
        });
    }

    @Test
    public void testSalvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("sucesso@email.com");
        usuario.setUser("sucessoUser"); // Corrigido para setUser
        usuario.setSenha("password");

        this.serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId());
    }

    @Test
    public void testSalvarUsuarioComNomeCurtoLancaExcecao() {
        Usuario usuario = new Usuario();
        usuario.setEmail("curto@email.com");
        usuario.setUser("jo"); // Menos que 3 caracteres (dispara o @Size da sua classe)
        usuario.setSenha("senha123");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }

    @Test
    public void testSalvarUsuarioComEmailInvalidoLancaExcecao() {
        Usuario usuario = new Usuario();
        usuario.setEmail("email_invalido_sem_arroba"); // Quebra a validação @Email
        usuario.setUser("usuarioTeste");
        usuario.setSenha("senha123");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }
}