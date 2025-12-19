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

    // --- TESTE 1: Salvar Usuário (Caminho Feliz) ---
    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste-service@email.com");
        usuario.setUser("usuario.teste");
        usuario.setSenha("123456");
        
        serviceUsuario.salvarUsuario(usuario);
        
        Assert.assertNotNull(usuario.getId());
    }

    // --- TESTE 2: Tentar Salvar Email Duplicado ---
    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioDuplicado() throws Exception {
        Usuario u1 = new Usuario();
        u1.setEmail("duplicado@email.com");
        u1.setUser("user1");
        u1.setSenha("123456");
        serviceUsuario.salvarUsuario(u1);

        Usuario u2 = new Usuario();
        u2.setEmail("duplicado@email.com"); // Mesmo e-mail
        u2.setUser("user2");
        u2.setSenha("654321");
        serviceUsuario.salvarUsuario(u2);
    }

    // --- TESTE 3: Validação de Nome Curto ---
    @Test(expected = ConstraintViolationException.class)
    public void validarNomeCurto() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("curto@email.com");
        u.setUser("ab"); 
        u.setSenha("123456");
        serviceUsuario.salvarUsuario(u);
    }

    // --- TESTE 4: Login ---
    @Test
    public void loginUser() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("login-service@email.com");
        u.setUser("userLogin");
        u.setSenha("123456");
        
        serviceUsuario.salvarUsuario(u);

        Usuario logado = serviceUsuario.loginUser("userLogin", u.getSenha());
        
        Assert.assertNotNull(logado);
        Assert.assertEquals(u.getId(), logado.getId());
    }
}