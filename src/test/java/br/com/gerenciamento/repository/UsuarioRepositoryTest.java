package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("luana@teste.com");
        usuario.setUser("luana");
        usuario.setSenha("123456");

        Usuario salvo = this.usuarioRepository.save(usuario);
        Assert.assertNotNull(salvo.getId());
        Assert.assertEquals("luana", salvo.getUser());
    }

    @Test
    public void buscarPorId() {
        Usuario usuario = new Usuario();
        usuario.setEmail("buscar@teste.com");
        usuario.setUser("buscarUser");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findById(usuario.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("buscarUser", encontrado.getUser());
    }

    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("deletar@teste.com");
        usuario.setUser("deleteMe");
        usuario.setSenha("senha123");
        this.usuarioRepository.save(usuario);

        Long id = usuario.getId();
        this.usuarioRepository.deleteById(id);

        Usuario encontrado = this.usuarioRepository.findById(id).orElse(null);
        Assert.assertNull(encontrado);
    }

    @Test
    public void buscarLogin() {
        Usuario usuario = new Usuario();
        usuario.setEmail("login_repo@teste.com");
        usuario.setUser("userRepo");
        usuario.setSenha("senhaRepo");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.buscarLogin("userRepo", "senhaRepo");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("userRepo", encontrado.getUser());
    }
}