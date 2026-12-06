package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void prepararBanco() {
        usuarioRepository.deleteAll();
    }

    @After
    public void limparBanco() {
        usuarioRepository.deleteAll();
    }

    private Usuario novoUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void findByEmailRetornaOUsuarioCadastradoENullParaEmailInexistente() {
        Usuario salvo = this.usuarioRepository.save(novoUsuario("lucas@exemplo.com", "lucas01", "senha123"));

        Usuario encontrado = this.usuarioRepository.findByEmail("lucas@exemplo.com");
        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@exemplo.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
        Assert.assertEquals("lucas01", encontrado.getUser());
        Assert.assertNull(inexistente);
    }

    @Test
    public void findByEmailRetornaOUsuarioCorretoQuandoHaVariosCadastrados() {
        this.usuarioRepository.save(novoUsuario("lucas@exemplo.com", "lucas01", "senha123"));
        Usuario maria = this.usuarioRepository.save(novoUsuario("maria@exemplo.com", "maria01", "senha456"));

        Usuario encontrado = this.usuarioRepository.findByEmail("maria@exemplo.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(maria.getId(), encontrado.getId());
        Assert.assertEquals("maria01", encontrado.getUser());
    }

    @Test
    public void buscarLoginComUsuarioESenhaCorretosRetornaOUsuario() {
        Usuario salvo = this.usuarioRepository.save(novoUsuario("joao@exemplo.com", "joao01", "senha123"));

        Usuario encontrado = this.usuarioRepository.buscarLogin("joao01", "senha123");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
    }

    @Test
    public void buscarLoginComSenhaIncorretaRetornaNull() {
        this.usuarioRepository.save(novoUsuario("ana@exemplo.com", "ana01", "senha123"));

        Usuario encontrado = this.usuarioRepository.buscarLogin("ana01", "senhaErrada");

        Assert.assertNull(encontrado);
    }
}
