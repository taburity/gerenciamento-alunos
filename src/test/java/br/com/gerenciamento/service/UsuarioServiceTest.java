package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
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

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuarioComSucesso() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("joao.teste1@gmail.com");
        u.setUser("joaoteste");
        u.setSenha("123456");

        serviceUsuario.salvarUsuario(u);

        Usuario salvo = usuarioRepository.findByEmail("joao.teste1@gmail.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("joaoteste", salvo.getUser());
    }

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {
        Usuario u1 = new Usuario();
        u1.setEmail("duplicado@gmail.com");
        u1.setUser("primeiro");
        u1.setSenha("123456");
        serviceUsuario.salvarUsuario(u1);

        Usuario u2 = new Usuario();
        u2.setEmail("duplicado@gmail.com"); 
        u2.setUser("segundo");
        u2.setSenha("senha789");

        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(u2);
        });
    }

    @Test
    public void salvarUsuarioSenhaDeveSerCriptografada() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("cripto@gmail.com");
        u.setUser("usuarioCripto");
        u.setSenha("minhaSenha");

        serviceUsuario.salvarUsuario(u);

        Usuario salvo = usuarioRepository.findByEmail("cripto@gmail.com");
        Assert.assertNotNull(salvo);

        String senhaCriptografada = Util.md5("minhaSenha");
        Assert.assertEquals(senhaCriptografada, salvo.getSenha());
    }

    @Test
    public void loginUserRetornaUsuarioQuandoExiste() throws Exception {
        Usuario u = new Usuario();
        u.setEmail("login@gmail.com");
        u.setUser("meulogin");
        u.setSenha("abc123");

        serviceUsuario.salvarUsuario(u);

        Usuario retorno = serviceUsuario.loginUser("meulogin", Util.md5("abc123"));

        Assert.assertNotNull(retorno);
        Assert.assertEquals("login@gmail.com", retorno.getEmail());
    }
}
