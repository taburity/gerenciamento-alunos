package br.com.gerenciamento.service;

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
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("jurandir@ufape.edu.br");
        usuario.setUser("Jurandir_Neto");
        usuario.setSenha("123456");

        this.serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId());
    }
}
