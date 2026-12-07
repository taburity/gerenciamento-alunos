package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.UUID;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    //TESTE 1: Salvar um usuário
    @Test
    public void salvarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setEmail("salvar" + UUID.randomUUID() + "@email.com");
        usuario.setUser("usuarioTeste");
        usuario.setSenha("123456");
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        Assert.assertNotNull(usuarioSalvo.getId());
        Assert.assertEquals(usuario.getEmail(), usuarioSalvo.getEmail());
    }

    // TESTE 2: Buscar usuário por e-mail
    @Test
    public void buscarUsuarioPorEmail() {
        Usuario usuario = new Usuario();
        usuario.setEmail("buscar" + UUID.randomUUID() + "@email.com");
        usuario.setUser("usuarioBusca");
        usuario.setSenha("123456");
        usuarioRepository.save(usuario);
        Usuario encontrado =
                usuarioRepository.findByEmail(usuario.getEmail());

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getEmail(), encontrado.getEmail());
    }

    // TESTE 3: Buscar e-mail inexistente
    @Test
    public void buscarEmailInexistente() {
        Usuario encontrado = usuarioRepository.findByEmail(
                "inexistente" + UUID.randomUUID() + "@email.com"
        );

        Assert.assertNull(encontrado);
    }

    // TESTE 4: Verificar os dados do usuário salvo
    @Test
    public void verificarDadosUsuarioSalvo() {
        Usuario usuario = new Usuario();
        usuario.setEmail("dados" + UUID.randomUUID() + "@email.com");
        usuario.setUser("usuarioDados");
        usuario.setSenha("senha123");

        usuarioRepository.save(usuario);

        Usuario encontrado =
                usuarioRepository.findByEmail(usuario.getEmail());

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(usuario.getUser(), encontrado.getUser());
        Assert.assertEquals(usuario.getSenha(), encontrado.getSenha());
    }
}