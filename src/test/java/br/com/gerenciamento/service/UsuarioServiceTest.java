package br.com.gerenciamento.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuario() throws Exception {
        // salva primeiro
        Usuario usuario = new Usuario();
        usuario.setEmail("pedro@email.com");
        usuario.setUser("pedro");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(usuario);

        // tenta salvar duplicado -> espera exceção
        Usuario usuario1 = new Usuario();
        usuario1.setEmail("pedro@email.com");
        usuario1.setUser("maria");
        usuario1.setSenha("654321");

        Assert.assertThrows(br.com.gerenciamento.exception.EmailExistsException.class, () -> serviceUsuario.salvarUsuario(usuario1));
    }

    @Test
    public void loginUser() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("pedro@email.com");
        usuario.setUser("pedro");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);
        // Tenta logar usando a senha criptografada que ficou salva no objeto
        Usuario usuarioLogado = serviceUsuario.loginUser("pedro", usuario.getSenha());
        // Verifica se o login encontrou o usuário
        Assert.assertTrue(usuarioLogado != null);
    }

    @Test
    public void loginUserComErro() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("pedro@email.com");
        usuario.setUser("pedro");
        usuario.setSenha("senha123");
        serviceUsuario.salvarUsuario(usuario);

        // Tenta logar usando uma senha inventada/errada
        Usuario usuarioLogado = serviceUsuario.loginUser("pedro", "senhaerrada");

        // Verifica se o login falhou e retornou nulo
        Assert.assertTrue(usuarioLogado == null);
    }

    @Test
    public void criptografiaDeSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("pedro@email.com");
        usuario.setUser("pedro");
        usuario.setSenha("senha123"); // Senha original

        serviceUsuario.salvarUsuario(usuario);

        // Verifica que a senha agora não é mais igual a "senha123"
        Assert.assertNotEquals("senha123", usuario.getSenha());
    }

}
