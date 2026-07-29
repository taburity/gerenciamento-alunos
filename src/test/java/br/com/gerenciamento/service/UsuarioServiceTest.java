package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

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
    public void salvarUsuarioShouldSaveNewUser() throws Exception {
        Usuario usuario = createUsuario("teste1@dominio.com", "teste1", "senha1");
        serviceUsuario.salvarUsuario(usuario);

        Usuario encontrado = usuarioRepository.findByEmail("teste1@dominio.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("teste1", encontrado.getUser());
        Assert.assertEquals(Util.md5("senha1"), encontrado.getSenha());
    }

    @Test
    public void salvarUsuarioDuplicateEmailThrowsEmailExistsException() throws Exception {
        serviceUsuario.salvarUsuario(createUsuario("teste2@dominio.com", "teste2", "senha2"));

        Assert.assertThrows(EmailExistsException.class, () -> serviceUsuario.salvarUsuario(createUsuario("teste2@dominio.com", "teste22", "senha22")));
    }

    @Test
    public void loginUserReturnsUserWhenCredentialsAreValid() throws Exception {
        Usuario usuario = createUsuario("login@dominio.com", "loginuser", "secretpass");
        serviceUsuario.salvarUsuario(usuario);

        Usuario found = serviceUsuario.loginUser("loginuser", Util.md5("secretpass"));
        Assert.assertNotNull(found);
        Assert.assertEquals("loginuser", found.getUser());
    }

    @Test
    public void loginUserReturnsNullWhenCredentialsAreInvalid() throws Exception {
        Usuario usuario = createUsuario("outro@dominio.com", "useroutro", "senha123");
        serviceUsuario.salvarUsuario(usuario);

        Usuario found = serviceUsuario.loginUser("useroutro", "invalidpass");
        Assert.assertNull(found);
    }
}

