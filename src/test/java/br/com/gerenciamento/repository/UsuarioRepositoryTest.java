package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Before
    public void limparBancoAntes() {
        limparTabelaUsuario();
    }

    @After
    public void limparBancoDepois() {
        limparTabelaUsuario();
    }

    private void limparTabelaUsuario() {
        jdbcTemplate.execute("TRUNCATE TABLE usuario RESTART IDENTITY AND COMMIT NO CHECK");
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    // OBRIGATORIO: e-mail cadastrado retorna o usuario; e-mail inexistente retorna null
    @Test
    public void findByEmailRetornaUsuarioCadastradoENullParaEmailInexistente() {
        // Arrange
        Usuario salvo = usuarioRepository.save(criarUsuario("maria@teste.com", "maria", "abc123"));

        // Act
        Usuario encontrado = usuarioRepository.findByEmail("maria@teste.com");
        Usuario inexistente = usuarioRepository.findByEmail("inexistente@teste.com");

        // Assert
        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
        Assert.assertEquals("maria@teste.com", encontrado.getEmail());
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginComCredenciaisCorretasRetornaUsuario() {
        // Arrange
        Usuario salvo = usuarioRepository.save(criarUsuario("maria@teste.com", "maria", "abc123"));

        // Act
        Usuario encontrado = usuarioRepository.buscarLogin("maria", "abc123");

        // Assert
        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
    }

    @Test
    public void buscarLoginComSenhaIncorretaRetornaNull() {
        // Arrange
        usuarioRepository.save(criarUsuario("maria@teste.com", "maria", "abc123"));

        // Act
        Usuario encontrado = usuarioRepository.buscarLogin("maria", "senhaErrada");

        // Assert
        Assert.assertNull(encontrado);
    }

    @Test
    public void saveGeraIdEFindByIdRetornaOUsuarioSalvo() {
        // Arrange
        Usuario usuario = criarUsuario("pedro@teste.com", "pedro", "abc123");

        // Act
        Usuario salvo = usuarioRepository.save(usuario);
        Optional<Usuario> encontrado = usuarioRepository.findById(salvo.getId());

        // Assert
        Assert.assertNotNull(salvo.getId());
        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("pedro@teste.com", encontrado.get().getEmail());
        Assert.assertEquals("pedro", encontrado.get().getUser());
    }
}