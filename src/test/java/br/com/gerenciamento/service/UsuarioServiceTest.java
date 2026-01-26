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

    @Test
    public void salvarEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("emailduplicado@gmail.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("emailduplicado@gmail.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario2);

        Assert.assertThrows(br.com.gerenciamento.exception.EmailExistsException.class, ()->{
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void loginComSucesso() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@gmail.com");
        usuario.setUser("usuario");
        usuario.setSenha("senha1234");
        this.serviceUsuario.salvarUsuario(usuario);

        String senhaCriptografada = br.com.gerenciamento.util.Util.md5("senha1234");
        Usuario logado = this.serviceUsuario.loginUser("usuario", senhaCriptografada);
        Assert.assertNotNull(logado);
    }

    @Test
    public void verificarSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setSenha("senha1234");
        usuario.setEmail("usuario1@gmail.com");
        usuario.setUser("usuarioCriptografado");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotEquals("senha1234", usuario.getSenha());
    }
}
