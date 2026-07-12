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

    @Test
    public void buscarLogin() { // OBRIGATÓRIO DA ATIVIDADE #1
        Usuario usuario = new Usuario();
        usuario.setUser("marcelo");
        usuario.setSenha("senha123");
        usuario.setEmail("marcelo@email.com");
        usuarioRepository.save(usuario);

        // Corrigido: Passando os dois parâmetros (String, String) que a sua interface exige
        Usuario encontrado = usuarioRepository.buscarLogin("marcelo", "senha123");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("marcelo@email.com", encontrado.getEmail());
    }

    @Test
    public void testSalvarUsuarioDiretoNoBanco() {
        Usuario usuario = new Usuario();
        usuario.setUser("admin");
        usuario.setSenha("admin123");
        usuario.setEmail("admin@email.com");
        Usuario salvo = usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }

    @Test
    public void testBuscarUsuarioPorId() {
        Usuario usuario = new Usuario();
        usuario.setUser("lucas_user");
        usuario.setSenha("pwd123");
        usuario.setEmail("lucas@email.com");
        Usuario salvo = usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("lucas_user", encontrado.getUser());
    }

    @Test
    public void testDeletarUsuarioRepository() {
        Usuario usuario = new Usuario();
        usuario.setUser("deletar_me");
        usuario.setSenha("123");
        usuario.setEmail("del@email.com");
        Usuario salvo = usuarioRepository.save(usuario);

        usuarioRepository.deleteById(salvo.getId());
        boolean existe = usuarioRepository.existsById(salvo.getId());
        Assert.assertFalse(existe);
    }
}