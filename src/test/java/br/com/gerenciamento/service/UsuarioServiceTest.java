package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuarioComSucesso() throws Exception{
        Usuario usuario = new Usuario(); 
        usuario.setId(1L);
        usuario.setEmail("teste@gmail.com");
        usuario.setUser("Henrique");
        usuario.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getSenha()); 
        Assert.assertNotEquals("123456", usuario.getSenha());
    }

    @Test
    public void loginUsuarioComSucesso() throws Exception{
        Usuario usuario = new Usuario(); 
        usuario.setId(2L);
        usuario.setEmail("teste@gmail.com");
        usuario.setUser("Bruno");
        usuario.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario);

        String senhaCriptografada = Util.md5("123456"); 
        Usuario usuarioLogado = serviceUsuario.loginUser("Bruno", senhaCriptografada); 
        Assert.assertNotNull(usuarioLogado); 
        Assert.assertEquals("Bruno", usuarioLogado.getUser());
    }

    @Test
    public void loginUsuarioInvalido(){
        Usuario usuarioLogado = serviceUsuario.loginUser("naoExite", "errada"); 
        Assert.assertNull(usuarioLogado); 
    }

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception{
        Usuario usuario1 = new Usuario(); 
        usuario1.setId(2L);
        usuario1.setEmail("teste@gmail.com");
        usuario1.setUser("Bruno");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario(); 
        usuario2.setId(3L);
        usuario2.setEmail("teste@gmail.com");
        usuario2.setUser("Silva");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> {serviceUsuario.salvarUsuario(usuario2);});
    }
}
