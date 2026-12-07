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

    private Usuario criarUsuario(String user, String email, String senha) {
        Usuario usuario = new Usuario();
        usuario.setUser(user);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void findByEmailRetornaUsuarioOuNull() {
        Usuario usuario = this.usuarioRepository.save(criarUsuario("ana", "ana@email.com", "senha"));

        Usuario encontrado = this.usuarioRepository.findByEmail("ana@email.com");
        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@email.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getId(), encontrado.getId());
        Assert.assertEquals("ana", encontrado.getUser());
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginComDadosCorretosRetornaUsuario() {
        Usuario usuario = this.usuarioRepository.save(criarUsuario("paulo", "paulo@email.com", "abc123"));

        Usuario encontrado = this.usuarioRepository.buscarLogin("paulo", "abc123");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getId(), encontrado.getId());
    }

    @Test
    public void buscarLoginComSenhaErradaRetornaNull() {
        this.usuarioRepository.save(criarUsuario("julia", "julia@email.com", "certa"));

        Usuario encontrado = this.usuarioRepository.buscarLogin("julia", "errada");

        Assert.assertNull(encontrado);
    }

    @Test
    public void saveGeraIdEPermiteBuscarPorId() {
        Usuario usuario = this.usuarioRepository.save(criarUsuario("marcos", "marcos@email.com", "123"));

        Assert.assertNotNull(usuario.getId());
        Assert.assertTrue(this.usuarioRepository.findById(usuario.getId()).isPresent());
    }
}
