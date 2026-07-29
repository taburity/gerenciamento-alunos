package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.*;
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

    private Usuario createUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void buscarLoginReturnsUserWhenCredentialsMatch() {
        Usuario usuario = createUsuario("login@dominio.com", "usuarioTeste", "senha123");
        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin("usuarioTeste", "senha123");
        Assert.assertNotNull(resultado);
        Assert.assertEquals("usuarioTeste", resultado.getUser());
    }

    @Test
    public void buscarLoginReturnsNullWhenCredentialsDoNotMatch() {
        Usuario usuario = createUsuario("login2@dominio.com", "usuarioTeste2", "senha123");
        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin("usuarioTeste2", "senhaErrada");
        Assert.assertNull(resultado);
    }

    @Test
    public void findByEmailReturnsExistingUser() {
        Usuario usuario = createUsuario("email@dominio.com", "usuarioEmail", "senha123");
        usuarioRepository.save(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("email@dominio.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("usuarioEmail", encontrado.getUser());
    }

    @Test
    public void saveUsuarioAndFindByEmailWorks() {
        Usuario usuario = createUsuario("email2@dominio.com", "usuarioEmail2", "senha123");
        usuarioRepository.save(usuario);

        Assert.assertTrue(usuarioRepository.findByEmail("email2@dominio.com") != null);
    }
}

