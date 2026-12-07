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

    private Usuario novoUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioComEmailDuplicadoLancaEmailExistsException() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("duplicado@teste.com", "usuario1", "senha123"));

        Usuario outro = novoUsuario("duplicado@teste.com", "usuario2", "outraSenha");

        Assert.assertThrows(EmailExistsException.class,
                () -> this.serviceUsuario.salvarUsuario(outro));
        Assert.assertEquals(1, this.usuarioRepository.count());
    }

    @Test
    public void salvarUsuarioPersisteUsuario() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("novo@teste.com", "novoUser", "senha123"));

        Usuario salvo = this.usuarioRepository.findByEmail("novo@teste.com");

        Assert.assertNotNull(salvo);
        Assert.assertNotNull(salvo.getId());
        Assert.assertEquals("novoUser", salvo.getUser());
    }

    @Test
    public void salvarUsuarioCriptografaSenhaComMd5() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("cripto@teste.com", "criptoUser", "senha123"));

        Usuario salvo = this.usuarioRepository.findByEmail("cripto@teste.com");

        Assert.assertNotEquals("senha123", salvo.getSenha());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void loginUserComCredenciaisValidasRetornaUsuario() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("login@teste.com", "loginUser", "senha123"));

        Usuario logado = this.serviceUsuario.loginUser("loginUser", Util.md5("senha123"));

        Assert.assertNotNull(logado);
        Assert.assertEquals("login@teste.com", logado.getEmail());
    }

    @Test
    public void loginUserComSenhaErradaRetornaNull() throws Exception {
        this.serviceUsuario.salvarUsuario(novoUsuario("erro@teste.com", "erroUser", "senha123"));

        Assert.assertNull(this.serviceUsuario.loginUser("erroUser", Util.md5("senhaErrada")));
    }
}
