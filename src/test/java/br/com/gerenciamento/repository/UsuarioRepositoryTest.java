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

    private static String emailUnico() {
        return UUID.randomUUID() + "@teste.com";
    }

    private static Usuario novoUsuario(String email, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser("u" + UUID.randomUUID().toString().substring(0, 8));
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void findByEmailRetornaUsuarioCadastradoENullParaEmailInexistente() {
        String email = emailUnico();
        Usuario salvo = this.usuarioRepository.save(novoUsuario(email, "hash123"));

        Usuario encontrado = this.usuarioRepository.findByEmail(email);

        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
        Assert.assertEquals(email, encontrado.getEmail());
        Assert.assertEquals(salvo.getUser(), encontrado.getUser());

        String emailInexistente = emailUnico();
        Assert.assertNull(this.usuarioRepository.findByEmail(emailInexistente));
    }

    @Test
    public void buscarLoginComCredenciaisValidasRetornaUsuario() {
        String senha = "hash123";
        Usuario salvo = this.usuarioRepository.save(novoUsuario(emailUnico(), senha));

        Usuario logado = this.usuarioRepository.buscarLogin(salvo.getUser(), senha);

        Assert.assertNotNull(logado);
        Assert.assertEquals(salvo.getId(), logado.getId());
    }

    @Test
    public void buscarLoginComSenhaIncorretaOuUsuarioInexistenteRetornaNull() {
        Usuario salvo = this.usuarioRepository.save(novoUsuario(emailUnico(), "hash123"));

        Assert.assertNull(this.usuarioRepository.buscarLogin(salvo.getUser(), "outraSenha"));
        Assert.assertNull(this.usuarioRepository.buscarLogin("naoexiste" + UUID.randomUUID().toString().substring(0, 4), "hash123"));
    }

    @Test
    public void saveGeraIdEPersisteTodosOsCampos() {
        String email = emailUnico();
        Usuario usuario = novoUsuario(email, "hash123");

        Usuario salvo = this.usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
        Usuario doBanco = this.usuarioRepository.findById(salvo.getId()).orElseThrow();
        Assert.assertEquals(email, doBanco.getEmail());
        Assert.assertEquals(usuario.getUser(), doBanco.getUser());
        Assert.assertEquals("hash123", doBanco.getSenha());
    }
}
