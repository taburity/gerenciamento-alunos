package br.com.gerenciamento.service;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.exception.EmailExistsException;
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

    private Usuario criarUsuario(String email) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser("usuarioTeste");
        usuario.setSenha("123456");
        return usuario;
    }

    @Test
    public void testarEmailDuplicado() throws Exception {
        serviceUsuario.salvarUsuario(criarUsuario("duplicado@teste.com"));

        Assert.assertThrows(EmailExistsException.class, () ->
            serviceUsuario.salvarUsuario(criarUsuario("duplicado@teste.com")));
    }

    @Test
    public void salvarUsuarioValido() throws Exception {
        Usuario usuario = criarUsuario("valido@teste.com");
        serviceUsuario.salvarUsuario(usuario);
        Assert.assertNotNull(usuario.getId());
    }

    @Test
    public void testarCriptografiaSenha() throws Exception {
        Usuario usuario = criarUsuario("senha@teste.com");
        serviceUsuario.salvarUsuario(usuario);
        Assert.assertEquals(Util.md5("123456"), usuario.getSenha());
    }

    @Test
    public void testarLoginInexistente() {
        Assert.assertNull(serviceUsuario.loginUser("inexistente", "000000"));
    }
}
