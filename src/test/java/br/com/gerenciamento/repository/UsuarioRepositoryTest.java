
package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class UsuarioRepositoryTest {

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
    public void buscarUsuarioPorEmail() {

        Usuario usuario = usuarioRepository.save(
            criarUsuario(
                "mariana",
                "mariana@email.com",
                "senha123"
            )
        );

        Usuario resultado = usuarioRepository.findByEmail(
            "mariana@email.com"
        );

        Assert.assertNotNull(resultado);
        Assert.assertEquals(usuario.getId(), resultado.getId());
        Assert.assertEquals(usuario.getUser(), resultado.getUser());
        Assert.assertEquals(usuario.getEmail(), resultado.getEmail());

        Usuario inexistente = usuarioRepository.findByEmail(
            "inexistente@email.com"
        );

        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginComCredenciaisValidas() {

        Usuario usuario = usuarioRepository.save(
            criarUsuario(
                "carlos",
                "carlos@email.com",
                "senha123"
            )
        );

        Usuario resultado = usuarioRepository.buscarLogin(
            "carlos", "senha123"
        );

        Assert.assertNotNull(resultado);
        Assert.assertEquals(usuario.getId(), resultado.getId());
        Assert.assertEquals("carlos", resultado.getUser());
        Assert.assertEquals("carlos@email.com", resultado.getEmail());
    }

    @Test
    public void buscarLoginComSenhaIncorreta() {

        usuarioRepository.save(
            criarUsuario(
                "fernanda",
                "fernanda@email.com",
                "senha123"
            )
        );

        Usuario resultado = usuarioRepository.buscarLogin(
            "fernanda", "senhaErrada"
        );

        Assert.assertNull(resultado);
    }

    @Test
    public void atualizarEmailDoUsuario() {

        Usuario usuario = usuarioRepository.save(
            criarUsuario(
                "roberto",
                "roberto@email.com",
                "senha123"
            )
        );

        Long id = usuario.getId();

        usuario.setEmail("novo@email.com");

        usuarioRepository.saveAndFlush(usuario);

        Usuario resultado = usuarioRepository.findByEmail(
            "novo@email.com"
        );

        Assert.assertNotNull(resultado);
        Assert.assertEquals(id, resultado.getId());
        Assert.assertEquals("novo@email.com", resultado.getEmail());
        Assert.assertEquals("roberto", resultado.getUser());

        Assert.assertNull(
            usuarioRepository.findByEmail("roberto@email.com")
        );
    }
}

