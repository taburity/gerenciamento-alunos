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
        usuario.setEmail("usuario1@ufape.edu.br");
        usuario.setUser("user1");
        usuario.setSenha("senha123");

        this.serviceUsuario.salvarUsuario(usuario);
        
        // Testa se o login funciona após salvar, o que confirma o sucesso
        Usuario logado = this.serviceUsuario.loginUser("user1", usuario.getSenha());
        Assert.assertNotNull(logado);
    }

    @Test
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@ufape.edu.br");
        usuario1.setUser("user2");
        usuario1.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@ufape.edu.br"); // Mesmo e-mail
        usuario2.setUser("user3");
        usuario2.setSenha("outrasenha");

        // Obrigatório: Espera que lance EmailExistsException
        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login_teste@ufape.edu.br");
        usuario.setUser("teste_login");
        usuario.setSenha("minhasenha");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("teste_login", usuario.getSenha());
        Assert.assertEquals("login_teste@ufape.edu.br", logado.getEmail());
    }

    @Test
    public void loginInvalido() {
        // Tenta logar com dados que não existem no banco
        Usuario logado = this.serviceUsuario.loginUser("usuario_fantasma", "erro");
        Assert.assertNull(logado);
    }
}