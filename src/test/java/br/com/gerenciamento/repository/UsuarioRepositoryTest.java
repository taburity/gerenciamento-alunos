package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("pesquisa@ufape.edu.br");
        usuario.setUser("userpesquisa");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("pesquisa@ufape.edu.br");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userpesquisa", encontrado.getUser());

        Usuario inexistente = this.usuarioRepository.findByEmail("naoexiste@ufape.edu.br");
        Assert.assertNull(inexistente);
    }

    @Test
    public void buscarLoginValido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("valido@ufape.edu.br");
        usuario.setUser("uservalido");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("uservalido", "senha123");
        Assert.assertNotNull(logado);
        Assert.assertEquals("valido@ufape.edu.br", logado.getEmail());
    }

    @Test
    public void buscarLoginInvalido() {
        Usuario usuario = new Usuario();
        usuario.setEmail("invalido@ufape.edu.br");
        usuario.setUser("userinvalido");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("userinvalido", "senhaerrada");
        Assert.assertNull(logado);
    }

    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar@ufape.edu.br");
        usuario.setUser("userdeletar");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Long id = usuario.getId();
        this.usuarioRepository.deleteById(id);

        Optional<Usuario> resultado = this.usuarioRepository.findById(id);
        Assert.assertFalse(resultado.isPresent());
    }
}