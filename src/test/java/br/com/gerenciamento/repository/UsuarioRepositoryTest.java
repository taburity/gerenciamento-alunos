package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.security.NoSuchAlgorithmException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("contato@teste.com");
        usuario.setUser("usuario_email");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.findByEmail("contato@teste.com");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("usuario_email", resultado.getUser());
    }

    @Test
    public void buscarLoginSucesso() throws NoSuchAlgorithmException {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@sucesso.com");
        usuario.setUser("user_valido");

        usuario.setSenha(Util.md5("senha123"));
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("user_valido", Util.md5("senha123"));

        Assert.assertNotNull(logado);
        Assert.assertEquals("login@sucesso.com", logado.getEmail());
    }

    @Test
    public void buscarLoginFalha() throws NoSuchAlgorithmException {
        Usuario usuario = new Usuario();
        usuario.setEmail("login@falha.com");
        usuario.setUser("user_falha");
        usuario.setSenha(Util.md5("senhaCorreta"));
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("user_falha", Util.md5("senhaIncorreta"));

        Assert.assertNull(resultado);
    }

    @Test
    public void salvarEAlterarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("original@teste.com");
        usuario.setUser("original");
        usuario.setSenha("123");
        this.usuarioRepository.save(usuario);


        usuario.setUser("alterado");
        this.usuarioRepository.save(usuario);

        Usuario usuarioAlterado = this.usuarioRepository.findById(usuario.getId()).get();
        Assert.assertEquals("alterado", usuarioAlterado.getUser());
        Assert.assertEquals("original@teste.com", usuarioAlterado.getEmail());
    }

}
