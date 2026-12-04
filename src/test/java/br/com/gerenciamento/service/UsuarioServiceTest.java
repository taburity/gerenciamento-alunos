
package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario criarUsuario(
            String nome, String email, String senha) {

        Usuario usuario = new Usuario();
        usuario.setUser(nome);
        usuario.setEmail(email);
        usuario.setSenha(senha);

        return usuario;
    }

    @Test
    public void salvarUsuarioComEmailDuplicado() throws Exception {

        Usuario usuario1 = criarUsuario(
            "mariana", "mariana@email.com", "senha123"
        );

        Usuario usuario2 = criarUsuario(
            "fernanda", "mariana@email.com", "senha456"
        );

        serviceUsuario.salvarUsuario(usuario1);

        Assert.assertThrows(
            EmailExistsException.class,
            () -> serviceUsuario.salvarUsuario(usuario2)
        );
    }

    @Test
    public void salvarUsuarioValido() throws Exception {

        Usuario usuario = criarUsuario(
            "carlos", "carlos@email.com", "senha123"
        );

        serviceUsuario.salvarUsuario(usuario);

        Usuario resultado = usuarioRepository.findByEmail(
            "carlos@email.com"
        );

        Assert.assertNotNull(resultado);
        Assert.assertNotNull(resultado.getId());
        Assert.assertEquals("carlos", resultado.getUser());
        Assert.assertEquals(
            "carlos@email.com", resultado.getEmail()
        );
        Assert.assertEquals(
            Util.md5("senha123"), resultado.getSenha()
        );
        Assert.assertNotEquals(
            "senha123", resultado.getSenha()
        );
    }

    @Test
    public void realizarLoginComCredenciaisValidas()
            throws Exception {

        Usuario usuario = criarUsuario(
            "roberto", "roberto@email.com", "senha123"
        );

        serviceUsuario.salvarUsuario(usuario);

        Usuario resultado = serviceUsuario.loginUser(
            "roberto", Util.md5("senha123")
        );

        Assert.assertNotNull(resultado);
        Assert.assertEquals(usuario.getId(), resultado.getId());
        Assert.assertEquals("roberto", resultado.getUser());
    }

    @Test
    public void realizarLoginComSenhaIncorreta()
            throws Exception {

        Usuario usuario = criarUsuario(
            "patricia", "patricia@email.com", "senha123"
        );

        serviceUsuario.salvarUsuario(usuario);

        Usuario resultado = serviceUsuario.loginUser(
            "patricia", Util.md5("senhaErrada")
        );

        Assert.assertNull(resultado);
    }
}
