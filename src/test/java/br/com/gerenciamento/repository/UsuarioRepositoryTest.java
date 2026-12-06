package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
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

    private Usuario criarUsuarioPadrao() {
        Usuario usuario = new Usuario();
        usuario.setEmail("usuario123@gmail.com");
        usuario.setUser("usr123");
        usuario.setSenha("12345678");
        return usuario;
    }

    @Test
    public void findByEmail() {
        Usuario usuario = criarUsuarioPadrao();
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail(usuario.getEmail());
        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getId(), encontrado.getId());
        Assert.assertEquals(usuario.getEmail(), encontrado.getEmail());

        Usuario inexistente = this.usuarioRepository.findByEmail("email_que_nao_existe@gmail.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = criarUsuarioPadrao();
        usuario.setUser("loginTeste");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("loginTeste", "senha123");
        Assert.assertNotNull(logado);
        Assert.assertEquals(usuario.getId(), logado.getId());

        Usuario senhaErrada = this.usuarioRepository.buscarLogin("loginTeste", "errada");
        Assert.assertNull(senhaErrada);
    }

    @Test
    public void findById() {
        Usuario usuario = criarUsuarioPadrao();
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findById(usuario.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getUser(), encontrado.getUser());
    }

    @Test
    public void deleteById() {
        Usuario usuario = criarUsuarioPadrao();
        this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(usuario.getId());

        Usuario removido = this.usuarioRepository.findByEmail(usuario.getEmail());
        Assert.assertNull(removido);
    }
}