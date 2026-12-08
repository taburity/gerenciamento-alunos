package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Before;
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

    @Before
    public void limparBanco() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("duplicado@teste.com");
        usuario1.setUser("usuario1");
        usuario1.setSenha("123456");
        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = new Usuario();
        usuario2.setEmail("duplicado@teste.com");
        usuario2.setUser("usuario2");
        usuario2.setSenha("654321");

        Assert.assertThrows(EmailExistsException.class, () -> this.serviceUsuario.salvarUsuario(usuario2));
    }

    @Test
    public void salvarUsuarioValidoECriptografarSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("valido@teste.com");
        usuario.setUser("ana_silva");
        usuario.setSenha("senha123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario salvo = this.usuarioRepository.findByEmail("valido@teste.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("valido@teste.com", salvo.getEmail());
        Assert.assertEquals("ana_silva", salvo.getUser());
        Assert.assertNotEquals("senha123", salvo.getSenha());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void loginUsuarioComCredenciaisValidas() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@teste.com");
        usuario.setUser("carlos_dev");
        usuario.setSenha("segredo123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("carlos_dev", Util.md5("segredo123"));
        Assert.assertNotNull(logado);
        Assert.assertEquals("carlos_dev", logado.getUser());
        Assert.assertEquals("login@teste.com", logado.getEmail());
    }

    @Test
    public void loginUsuarioComSenhaIncorreta() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("erro@teste.com");
        usuario.setUser("joao_dev");
        usuario.setSenha("correta123");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser("joao_dev", Util.md5("errada999"));
        Assert.assertNull(logado);
    }
}
