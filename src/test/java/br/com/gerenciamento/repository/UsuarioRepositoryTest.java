package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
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
public class UsuarioRepositoryTest {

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
    public void buscarLogin() {
        Usuario usuario = criarUsuario("ana@email.com", "ana123", "123456");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("ana123", "123456");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("ana@email.com", resultado.getEmail());
    }

    @Test
    public void naoDeveEncontrarUsuarioComSenhaIncorreta() {
        Usuario usuario = criarUsuario("arlos@email.com", "carlos01", "senhaCerta");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("carlos01", "senhaErrada");

        Assert.assertNull(resultado);
    }

    @Test
    public void EncontraUsuarioCadastrado() {
        Usuario usuario = criarUsuario("ranna@gmail.com", "ranna", "senhaR");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.findByEmail("ranna@gmail.com");

        Assert.assertNotNull(resultado);
        Assert.assertEquals("ranna", resultado.getUser());
    }

    @Test
    public void buscarLoginComUsuarioInexistenteRetornaNulo() {
        Usuario resultado = this.usuarioRepository.buscarLogin("usuarioNaoCadastrado", "123456");

        Assert.assertNull(resultado);
    }
}