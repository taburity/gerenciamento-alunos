package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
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
    public void salvarUsuarioCriptografado() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("crypto@teste.com");
        user.setUser("userCrypto");
        user.setSenha("minhaSenha123");
        
        this.serviceUsuario.salvarUsuario(user);
        
        // Verifica se a senha salva é diferente da original (foi aplicado MD5)
        Assert.assertNotEquals("minhaSenha123", user.getSenha());
        Assert.assertEquals(Util.md5("minhaSenha123"), user.getSenha());
    }

    @Test(expected = EmailExistsException.class)
    public void salvarEmailDuplicado() throws Exception {
        Usuario user1 = new Usuario();
        user1.setEmail("duplicado@teste.com");
        user1.setUser("user1");
        user1.setSenha("123");
        this.serviceUsuario.salvarUsuario(user1);

        Usuario user2 = new Usuario();
        user2.setEmail("duplicado@teste.com");
        user2.setUser("user2");
        user2.setSenha("456");
        this.serviceUsuario.salvarUsuario(user2);
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login_service@teste.com");
        user.setUser("serviceUser");
        user.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(user);

        // O login deve usar a senha criptografada
        Usuario logado = this.serviceUsuario.loginUser("serviceUser", Util.md5("senha123"));
        Assert.assertNotNull(logado);
    }

    @Test
    public void loginSenhaIncorreta() throws Exception {
        Usuario user = new Usuario();
        user.setEmail("login_fail@teste.com");
        user.setUser("failUser");
        user.setSenha("senhaCorreta");
        this.serviceUsuario.salvarUsuario(user);

        Usuario logado = this.serviceUsuario.loginUser("failUser", "senhaErrada");
        Assert.assertNull(logado);
    }
}