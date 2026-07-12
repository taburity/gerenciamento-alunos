package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

@RunWith(SpringRunner.class)
@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarEBuscarUsuarioPorId() {

        Usuario usuario = criarUsuario(
                "usuario1@email.com",
                "usuario1",
                "123456"
        );

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        Optional<Usuario> resultado =
                usuarioRepository.findById(usuarioSalvo.getId());

        Assert.assertTrue(resultado.isPresent());

        Assert.assertEquals(
                "usuario1@email.com",
                resultado.get().getEmail()
        );
    }

    @Test
    public void findByEmail() {

        Usuario usuario = criarUsuario(
                "buscar@email.com",
                "usuario2",
                "654321"
        );

        usuarioRepository.save(usuario);

        Usuario resultado =
                usuarioRepository.findByEmail("buscar@email.com");

        Assert.assertNotNull(resultado);

        Assert.assertEquals(
                "usuario2",
                resultado.getUser()
        );
    }

    @Test
    public void buscarLoginComCredenciaisValidas() {

        Usuario usuario = criarUsuario(
                "login@email.com",
                "usuarioLogin",
                "senhaCriptografada"
        );

        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin(
                "usuarioLogin",
                "senhaCriptografada"
        );

        Assert.assertNotNull(resultado);

        Assert.assertEquals(
                "login@email.com",
                resultado.getEmail()
        );
    }

    @Test
    public void buscarLoginComCredenciaisInvalidas() {

        Usuario usuario = criarUsuario(
                "outro@email.com",
                "usuarioCorreto",
                "senhaCorreta"
        );

        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin(
                "usuarioErrado",
                "senhaErrada"
        );

        Assert.assertNull(resultado);
    }


    private Usuario criarUsuario(
            String email,
            String user,
            String senha) {

        Usuario usuario = new Usuario();

        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);

        return usuario;
    }
}