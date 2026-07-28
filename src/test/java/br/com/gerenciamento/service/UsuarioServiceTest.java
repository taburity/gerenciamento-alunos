package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.TransactionSystemException;
import jakarta.validation.ConstraintViolationException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    
    @Test
    public void salvarUsuarioComEmailExistente() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("teste@email.com");
        usuario1.setUser("Arthur1");
        usuario1.setSenha("123456");
        
        // Salva o primeiro usuário
        this.serviceUsuario.salvarUsuario(usuario1); 

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("teste@email.com"); // Tentando usar o mesmo e-mail
        usuario2.setUser("Arthur2");
        usuario2.setSenha("654321");

        // Verifica se o sistema barra e lança a EmailExistsException
        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    // TESTE #2 - Salvando um usuário com sucesso

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("novo@email.com");
        usuario.setUser("NovoUser");
        usuario.setSenha("senhaForte123");

        // Salva e verifica se não houve erros e se gerou um ID
        this.serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId()); 
    }

    
   
    // TESTE #3 - Forçando erro na anotação @Email
    
    @Test
    public void salvarUsuarioComEmailInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("email-invalido"); // Formato propositalmente errado
        usuario.setUser("Arthur");
        usuario.setSenha("123456");

        // Mudamos a exceção esperada para ConstraintViolationException
        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }

    // TESTE #4 - Forçando erro na anotação @Size(min = 3)
   
    @Test
    public void salvarUsuarioComNomeMuitoCurto() {
        Usuario usuario = new Usuario();
        usuario.setEmail("valido@email.com");
        usuario.setUser("ab"); // Apenas 2 caracteres (o mínimo é 3)
        usuario.setSenha("123456");

        Assert.assertThrows(ConstraintViolationException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario);
        });
    }
}