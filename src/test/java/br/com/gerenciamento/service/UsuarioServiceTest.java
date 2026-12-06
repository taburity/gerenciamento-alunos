package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.After;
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
    public void prepararBanco() {
        usuarioRepository.deleteAll();
    }

    @After
    public void limparBanco() {
        usuarioRepository.deleteAll();
    }

    private Usuario novoUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioComEmailRepetidoLancaEmailExistsException() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("lucas@exemplo.com", "lucas01", "senha123"));
        Usuario duplicado = novoUsuario("lucas@exemplo.com", "outroLucas", "outraSenha");

        EmailExistsException excecao = Assert.assertThrows(EmailExistsException.class,
                () -> this.serviceUsuario.salvarUsuario(duplicado));

        Assert.assertTrue(excecao.getMessage().contains("lucas@exemplo.com"));
    }

    @Test
    public void salvarUsuarioArmazenaASenhaCriptografada() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("maria@exemplo.com", "maria01", "senha123"));

        Usuario salvo = this.usuarioRepository.findByEmail("maria@exemplo.com");

        Assert.assertNotNull(salvo);
        Assert.assertNotEquals("senha123", salvo.getSenha());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void loginUserComCredenciaisValidasRetornaOUsuario() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("joao@exemplo.com", "joao01", "senha123"));

        Usuario logado = this.serviceUsuario.loginUser("joao01", Util.md5("senha123"));

        Assert.assertNotNull(logado);
        Assert.assertEquals("joao@exemplo.com", logado.getEmail());
    }

    @Test
    public void loginUserComSenhaIncorretaRetornaNull() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("ana@exemplo.com", "ana01", "senha123"));

        Usuario logado = this.serviceUsuario.loginUser("ana01", Util.md5("senhaErrada"));

        Assert.assertNull(logado);
    }
}
