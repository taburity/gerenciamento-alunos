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
    public void limparBanco(){
        jdbcTemplate.execute("DELETE FROM usuario");
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioComEmailDuplicadoLancaExcecao() throws Exception {
        Usuario usuario1 = criarUsuario("duplicado@email.com", "usuario1", "1234");
        Usuario usuario2 = criarUsuario("duplicado@email.com", "usuario2", "5678");

        this.serviceUsuario.salvarUsuario((usuario1));

        Assert.assertThrows(EmailExistsException.class, () -> {
            this.serviceUsuario.salvarUsuario(usuario2);
        });
    }

    @Test
    public void salvarUsuarioValidoPersisteNoBanco() throws Exception {
        Usuario usuario = criarUsuario("valido@email.com", "valido", "1212");

        this.serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotNull(usuario.getId());
        Usuario salvo = usuarioRepository.findByEmail("valido@email.com");
        Assert.assertNotNull(salvo);
        Assert.assertEquals("valido", salvo.getUser());
    }

    @Test
    public void salvarUsuarioCriptografaSenha() throws Exception {
        Usuario usuario = criarUsuario("cripto@email.com", "cripto", "2121");

        this.serviceUsuario.salvarUsuario(usuario);

        Usuario salvo = usuarioRepository.findByEmail("cripto@email.com");
        Assert.assertNotEquals("2121", salvo.getSenha());
        Assert.assertEquals(Util.md5("2121"), salvo.getSenha());
    }

    @Test
    public void loginUserComCredenciaisCorretasRetornaUsuario() throws Exception{
        Usuario usuario = criarUsuario("credenciais.corretas@email.com", "loginuser", "1111");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario retorno = this.serviceUsuario.loginUser("loginuser", Util.md5("1111"));

        Assert.assertNotNull(retorno);
        Assert.assertEquals("credenciais.corretas@email.com", retorno.getEmail());
    }

    @Test
    public void loginUserComSenhaErradaRetornaNull() throws Exception{
        Usuario usuario = criarUsuario("senhaErrada@email.com", "erroUser", "senha0011");
        this.serviceUsuario.salvarUsuario(usuario);

        Usuario retorno = this.serviceUsuario.loginUser("erroUser", Util.md5("senha4040"));

        Assert.assertNull(retorno);
    }
}
