package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest 
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@ufape.edu.br");
        usuario.setUser("usuarioTeste");
        usuario.setSenha("123456");
        
        this.serviceUsuario.salvarUsuario(usuario);
        
        Assertions.assertNotEquals("123456", usuario.getSenha());
    }

    @Test
    public void salvarEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@ufape.edu.br");
        usuario1.setUser("usuario1");
        usuario1.setSenha("12321");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@ufape.edu.br");
        usuario2.setUser("usuario2");
        usuario2.setSenha("45654");

        Assertions.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@ufape.edu.br");
        usuario.setUser("loginUsuario");
        usuario.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("loginUsuario", Util.md5("senha123"));
        Assertions.assertNotNull(logado);
        Assertions.assertEquals("loginUsuario", logado.getUser());
    }

    @Test
    public void loginSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("errado@ufape.edu.br");
        usuario.setUser("usuarioReal");
        usuario.setSenha("senhaCorreta");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("usuarioReal", Util.md5("senhaIncorreta"));
        Assertions.assertNull(logado);
    }
}