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
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioComSucessoEHashSenha() throws Exception {
        Usuario usuario = criarUsuario("ana.silva@ufape.edu.br", "anasilva", "123456");
        serviceUsuario.salvarUsuario(usuario);

        Usuario salvo = usuarioRepository.findByEmail("ana.silva@ufape.edu.br");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("anasilva", salvo.getUser());
        Assert.assertEquals(Util.md5("123456"), salvo.getSenha());
    }

    @Test
    public void salvarUsuarioEmailDuplicadoLancaEmailExistsException() throws Exception {
        Usuario primeiro = criarUsuario("duplicado@ufape.edu.br", "userum", "senha123");
        serviceUsuario.salvarUsuario(primeiro);

        Usuario segundo = criarUsuario("duplicado@ufape.edu.br", "userdois", "senha456");
        Assert.assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(segundo);
        });
    }

    @Test
    public void loginUsuarioComCredenciaisValidas() throws Exception {
        Usuario usuario = criarUsuario("carlos.login@ufape.edu.br", "carlosdev", "segredo");
        serviceUsuario.salvarUsuario(usuario);

        Usuario autenticado = serviceUsuario.loginUser("carlosdev", Util.md5("segredo"));
        Assert.assertNotNull(autenticado);
        Assert.assertEquals("carlos.login@ufape.edu.br", autenticado.getEmail());
    }

    @Test
    public void loginUsuarioInvalidoRetornaNull() throws Exception {
        Usuario autenticado = serviceUsuario.loginUser("usuario_inexistente", Util.md5("senha_errada"));
        Assert.assertNull(autenticado);
    }
}