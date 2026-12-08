package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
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
    public void limparBase() {
        this.usuarioRepository.deleteAll();
    }

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("joao@email.com");
        usuario.setUser("joaosilva");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("joao@email.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("joao@email.com", encontrado.getEmail());
        Assert.assertEquals("joaosilva", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@email.com");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginComCredenciaisValidas() {
        Usuario usuario = new Usuario();
        usuario.setEmail("maria@email.com");
        usuario.setUser("mariadev");
        usuario.setSenha("senhaCripto123");
        Usuario salvo = this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("mariadev", "senhaCripto123");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
        Assert.assertEquals("maria@email.com", encontrado.getEmail());
    }

    @Test
    public void buscarLoginComCredenciaisInvalidas() {
        Usuario usuario = new Usuario();
        usuario.setEmail("pedro@email.com");
        usuario.setUser("pedrodev");
        usuario.setSenha("senhaCorreta");
        this.usuarioRepository.save(usuario);

        Usuario resultado = this.usuarioRepository.buscarLogin("pedrodev", "senhaIncorreta");
        Assert.assertNull(resultado);
    }

    @Test
    public void deletarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setEmail("remover@email.com");
        usuario.setUser("usuariorem");
        usuario.setSenha("123456");
        Usuario salvo = this.usuarioRepository.save(usuario);

        this.usuarioRepository.deleteById(salvo.getId());

        Assert.assertFalse(this.usuarioRepository.findById(salvo.getId()).isPresent());
        Assert.assertNull(this.usuarioRepository.findByEmail("remover@email.com"));
    }
}

