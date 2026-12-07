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

    private Usuario criarUsuario(String user, String email, String senha) {
        Usuario usuario = new Usuario();
        usuario.setUser(user);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void salvarUsuarioComEmailRepetidoLancaExcecao() throws Exception {
        this.serviceUsuario.salvarUsuario(criarUsuario("joao", "repetido@email.com", "123456"));

        Usuario outro = criarUsuario("maria", "repetido@email.com", "654321");

        Assert.assertThrows(EmailExistsException.class, () -> this.serviceUsuario.salvarUsuario(outro));
    }

    @Test
    public void salvarUsuarioCriptografaSenha() throws Exception {
        this.serviceUsuario.salvarUsuario(criarUsuario("carlos", "carlos@email.com", "minhaSenha"));

        Usuario salvo = this.usuarioRepository.findByEmail("carlos@email.com");

        Assert.assertNotNull(salvo);
        Assert.assertNotEquals("minhaSenha", salvo.getSenha());
        Assert.assertEquals(Util.md5("minhaSenha"), salvo.getSenha());
    }

    @Test
    public void loginUserComCredenciaisCorretasRetornaUsuario() throws Exception {
        this.serviceUsuario.salvarUsuario(criarUsuario("beatriz", "beatriz@email.com", "senha123"));

        Usuario logado = this.serviceUsuario.loginUser("beatriz", Util.md5("senha123"));

        Assert.assertNotNull(logado);
        Assert.assertEquals("beatriz@email.com", logado.getEmail());
    }

    @Test
    public void loginUserComSenhaErradaRetornaNull() throws Exception {
        this.serviceUsuario.salvarUsuario(criarUsuario("rafael", "rafael@email.com", "senhaCerta"));

        Usuario logado = this.serviceUsuario.loginUser("rafael", Util.md5("senhaErrada"));

        Assert.assertNull(logado);
    }
}
