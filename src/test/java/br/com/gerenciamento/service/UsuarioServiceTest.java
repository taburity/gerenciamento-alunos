package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Objects;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    Usuario usuario;

    @Autowired
    private ServiceUsuario serviceUsuario;

    public Usuario CriarUsuario(Long id, String nome, String email, String senha){
        Usuario usuario = new Usuario();
        usuario.setUser(nome);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        usuario.setId(id);

        return usuario;
    }

    @Test
    public void testSalvarUsuarioComSucesso() throws Exception {
        serviceUsuario.salvarUsuario(CriarUsuario(3L,"Shallan", "Shallan@gmail.com", "193949277"));

        Usuario user = serviceUsuario.loginUser("Shallan",Util.md5("193949277"));
        Assert.assertEquals("Shallan", user.getUser());
    }

    @Test (expected = br.com.gerenciamento.exception.EmailExistsException.class)
    public void testEmailExistsException() throws Exception {
        serviceUsuario.salvarUsuario(CriarUsuario(1L,"Emerson", "emerson@gmail.ufape.edu.br", "123456"));
        serviceUsuario.salvarUsuario(CriarUsuario(2L,"Kaladin", "emerson@gmail.ufape.edu.br", "2839990"));
    }

    @Test
    public void testLoginUserFalha() throws Exception {
        serviceUsuario.salvarUsuario(CriarUsuario(2L,"Kaladin", "kaladin@gmail.ufape.edu.br", "2839990"));
        Usuario userLogado = serviceUsuario.loginUser("Kaladin", Util.md5("3235634"));

        Assert.assertSame(null, userLogado);
    }

    @Test
    public void testLoginUserComSucesso() throws Exception {
        serviceUsuario.salvarUsuario(CriarUsuario(2L,"Kaladin", "kaladin@gmail.ufape.edu.br", "2839990"));
        Usuario userLogado = serviceUsuario.loginUser("Kaladin", Util.md5("2839990"));

        Assert.assertEquals("Kaladin", userLogado.getUser());
    }

}
