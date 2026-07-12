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
    public void salvarUsuarioComEmailDuplicado() throws Exception {

        Usuario usuario1 = new Usuario();
        usuario1.setEmail("teste@email.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");

        serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("teste@email.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("654321");

        Assert.assertThrows(
                EmailExistsException.class,
                () -> serviceUsuario.salvarUsuario(usuario2)
        );
    }
}