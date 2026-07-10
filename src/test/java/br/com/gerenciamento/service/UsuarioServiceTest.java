package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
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
        usuario.setEmail("service_sucesso@teste.com");
        usuario.setUser("user_service");
        usuario.setSenha("senha123");

        this.serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId());
    }

    @Test
    public void tentarSalvarEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@teste.com");
        usuario1.setUser("user1");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@teste.com");
        usuario2.setUser("user2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void efetuatLoginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login_ok@teste.com");
        usuario.setUser("loginUser");
        usuario.setSenha("minhaSenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("loginUser", br.com.gerenciamento.util.Util.md5("minhaSenha"));
        Assert.assertNotNull(logado);
    }

@Test
    public void tentarSalvarUsuarioComNomeInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste_valida@teste.com");
        usuario.setUser("Ab"); // Invalido: menor que 3 caracteres (violará o @Size)
        usuario.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }
}