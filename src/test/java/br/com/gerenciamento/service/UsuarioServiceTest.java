package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;


    private Usuario criarUsuario(String email, String usuario, String senha) {
        Usuario novoUsuario = new Usuario();
        novoUsuario.setEmail(email);
        novoUsuario.setUser(usuario);
        novoUsuario.setSenha(senha);
        return novoUsuario;
    }


    @Test
    public void salvarUsuario() throws Exception {
        Usuario primeiroUsuario = criarUsuario(
                "usuario@email.com",
                "usuarioUm",
                "123456"
        );

        Usuario segundoUsuario = criarUsuario(
                "usuario@email.com",
                "usuarioDois",
                "654321"
        );

        serviceUsuario.salvarUsuario(primeiroUsuario);

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(segundoUsuario);
        });
    }


    @Test
    public void salvarUsuarioComEmailDiferente() throws Exception {
        Usuario primeiroUsuario = criarUsuario(
                "primeiro@email.com",
                "primeiroUser",
                "111111"
        );

        Usuario segundoUsuario = criarUsuario(
                "segundo@email.com",
                "segundoUser",
                "222222"
        );

        serviceUsuario.salvarUsuario(primeiroUsuario);
        serviceUsuario.salvarUsuario(segundoUsuario);

        Assert.assertTrue(true);
    }


    @Test
    public void salvarUsuarioComDadosValidos() throws Exception {
        Usuario usuario = criarUsuario(
                "valido@email.com",
                "usuarioValido",
                "senha123"
        );

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertTrue(true);
    }


    @Test
    public void salvarUsuarioComOutroNomeDeUsuario() throws Exception {
        Usuario usuario = criarUsuario(
                "outro@email.com",
                "novoUsuario",
                "senha456"
        );

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertTrue(true);
    }
}