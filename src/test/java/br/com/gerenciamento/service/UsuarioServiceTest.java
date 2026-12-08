
package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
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

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    // Teste 1: verifica se um novo usuário pode ser cadastrado
    @Test
    public void salvarUsuarioValido() throws Exception {
        Usuario usuario = criarUsuario(
                "teste@email.com", "usuario1", "senha123");

        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioSalvo =
                this.usuarioRepository.findByEmail("teste@email.com");

        Assert.assertNotNull(usuarioSalvo);
        Assert.assertEquals("usuario1", usuarioSalvo.getUser());
    }

    // Teste 2: verifica se o sistema impede o cadastro de email duplicado
    @Test
    public void salvarUsuarioEmailDuplicado() throws Exception {
        Usuario usuario1 = criarUsuario(
                "duplicado@email.com", "usuario1", "senha123");

        this.serviceUsuario.salvarUsuario(usuario1);

        Usuario usuario2 = criarUsuario(
                "duplicado@email.com", "usuario2", "senha456");

        Assert.assertThrows(EmailExistsException.class,
                () -> this.serviceUsuario.salvarUsuario(usuario2));
    }

    // Teste 3: verifica se a senha é armazenada criptografada
    @Test
    public void salvarUsuarioCriptografaSenha() throws Exception {
        Usuario usuario = criarUsuario(
                "senha@email.com", "usuario2", "senha123");

        this.serviceUsuario.salvarUsuario(usuario);

        Usuario usuarioSalvo =
                this.usuarioRepository.findByEmail("senha@email.com");

        Assert.assertNotEquals("senha123", usuarioSalvo.getSenha());
        Assert.assertEquals(Util.md5("senha123"), usuarioSalvo.getSenha());
    }

    // Teste 4: verifica se o login encontra o usuário com as credenciais corretas
    @Test
    public void loginUsuarioValido() throws Exception {
        Usuario usuario = criarUsuario(
                "login@email.com", "usuario3", "senha123");

        this.serviceUsuario.salvarUsuario(usuario);

        String senhaCriptografada = Util.md5("senha123");

        Usuario usuarioEncontrado =
                this.serviceUsuario.loginUser("usuario3", senhaCriptografada);

        Assert.assertNotNull(usuarioEncontrado);
        Assert.assertEquals("login@email.com", usuarioEncontrado.getEmail());
    }
}
