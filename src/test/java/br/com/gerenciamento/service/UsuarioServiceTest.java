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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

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

    // OBRIGATORIO: dois usuarios com o mesmo e-mail -> EmailExistsException
    @Test
    public void salvarUsuarioComEmailDuplicadoLancaEmailExistsException() throws Exception {
        // Arrange
        this.serviceUsuario.salvarUsuario(criarUsuario("maria@teste.com", "maria", "abc123"));
        Usuario duplicado = criarUsuario("maria@teste.com", "maria2", "xyz789");

        // Act + Assert
        EmailExistsException excecao = Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(duplicado);
        });
        Assert.assertTrue(excecao.getMessage().contains("maria@teste.com"));
    }

    @Test
    public void salvarUsuarioValidoPersisteComSenhaCriptografada() throws Exception {
        // Arrange
        Usuario usuario = criarUsuario("joao@teste.com", "joao123", "senha123");

        // Act
        this.serviceUsuario.salvarUsuario(usuario);

        // Assert
        Usuario salvo = this.usuarioRepository.findByEmail("joao@teste.com");
        Assert.assertNotNull(salvo);
        Assert.assertNotEquals("senha123", salvo.getSenha());
        Assert.assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    public void loginUserComCredenciaisCorretasRetornaUsuario() throws Exception {
        // Arrange
        this.serviceUsuario.salvarUsuario(criarUsuario("joao@teste.com", "joao123", "senha123"));

        // Act (o login recebe a senha ja criptografada, como faz o controller)
        Usuario logado = this.serviceUsuario.loginUser("joao123", Util.md5("senha123"));

        // Assert
        Assert.assertNotNull(logado);
        Assert.assertEquals("joao@teste.com", logado.getEmail());
    }

    @Test
    public void loginUserComSenhaIncorretaRetornaNull() throws Exception {
        // Arrange
        this.serviceUsuario.salvarUsuario(criarUsuario("joao@teste.com", "joao123", "senha123"));

        // Act
        Usuario logado = this.serviceUsuario.loginUser("joao123", Util.md5("senhaErrada"));

        // Assert
        Assert.assertNull(logado);
    }
}