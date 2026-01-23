package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    UsuarioRepository usuarioRepository;

    @Before
    public void setup() {
        usuarioRepository.deleteAll();
    }

    @Test
    public void buscarPorId() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste.id@gmail.com");
        usuario.setSenha("123456");
        usuario.setUser("UserTestId");

        usuario = usuarioRepository.save(usuario);

        Long id = usuario.getId();
        boolean existe = usuarioRepository.existsById(id);

        Assert.assertTrue("Deve ser possível encontrar o usuário pelo id", existe);
    }

    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste.save@gmail.com");
        usuario.setSenha("123456");
        usuario.setUser("UserTestSave");

        usuario = usuarioRepository.save(usuario);

        Assert.assertNotNull("O ID não deveria ser nulo", usuario.getId());
    }

    @Test
    public void deletarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setUser("UserTestDel");
        usuario.setSenha("123456");
        usuario.setEmail("teste.del@gmail.com");

        usuario = usuarioRepository.save(usuario);
        Long id = usuario.getId();

        usuarioRepository.deleteById(id);

        boolean existe = usuarioRepository.existsById(id);
        Assert.assertFalse("O usuario não pode mais existir", existe);
    }

    @Test
    public void listagemDeUsuarios() {

        Usuario u1 = new Usuario();
        u1.setUser("List1");
        u1.setSenha("123");
        u1.setEmail("list1@gmail.com");
        usuarioRepository.save(u1);

        Usuario u2 = new Usuario();
        u2.setUser("List2");
        u2.setSenha("123");
        u2.setEmail("list2@gmail.com");
        usuarioRepository.save(u2);

        List<Usuario> lista = usuarioRepository.findAll();

        Assert.assertEquals("Devem haver exatamente 2 usuários cadastrados", 2, lista.size());
    }
}