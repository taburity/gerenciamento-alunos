package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.UUID;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;


    private static String emailUnico() {
        return UUID.randomUUID() + "@teste.com";
    }

    private static Usuario novoUsuario(String email, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser("u" + UUID.randomUUID().toString().substring(0, 8));
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioComEmailDuplicadoLancaEmailExistsException() throws Exception {
        String email = emailUnico();
        Usuario primeiro = novoUsuario(email, "senha123");
        Usuario duplicado = novoUsuario(email, "outraSenha");
        this.serviceUsuario.salvarUsuario(primeiro);

        EmailExistsException excecao = Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(duplicado);
        });

        Assert.assertTrue(excecao.getMessage().contains(email));
        Usuario noBanco = this.usuarioRepository.findByEmail(email);
        Assert.assertEquals(primeiro.getUser(), noBanco.getUser());
    }

    @Test
    public void salvarUsuarioGravaSenhaCriptografadaComMd5() throws Exception {
        String email = emailUnico();
        String senhaPura = "senha123";

        this.serviceUsuario.salvarUsuario(novoUsuario(email, senhaPura));

        Usuario noBanco = this.usuarioRepository.findByEmail(email);
        Assert.assertNotNull(noBanco);
        Assert.assertNotEquals(senhaPura, noBanco.getSenha());
        Assert.assertEquals(Util.md5(senhaPura), noBanco.getSenha());
    }

    @Test
    public void loginUserComCredenciaisValidasRetornaUsuario() throws Exception {
        String email = emailUnico();
        String senhaPura = "senha123";
        Usuario usuario = novoUsuario(email, senhaPura);
        String login = usuario.getUser();
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser(login, Util.md5(senhaPura));

        Assert.assertNotNull(logado);
        Assert.assertEquals(email, logado.getEmail());
    }

    @Test
    public void loginUserComSenhaIncorretaRetornaNull() throws Exception {
        Usuario usuario = novoUsuario(emailUnico(), "senha123");
        String login = usuario.getUser();
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario logado = this.serviceUsuario.loginUser(login, Util.md5("senhaErrada"));

        Assert.assertNull(logado);
    }
}
