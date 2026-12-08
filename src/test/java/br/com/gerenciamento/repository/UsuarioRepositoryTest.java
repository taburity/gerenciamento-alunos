
package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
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
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    // Teste 1: encontra usuário pelo email
    @Test
    public void findByEmail() {
        usuarioRepository.save(
                criarUsuario("teste@email.com", "usuario1", "senha123"));

        Usuario encontrado =
                usuarioRepository.findByEmail("teste@email.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("usuario1", encontrado.getUser());
    }

    // Teste 2: retorna null quando o email não existe
    @Test
    public void findByEmailInexistente() {
        Usuario encontrado =
                usuarioRepository.findByEmail("naoexiste@email.com");

        Assert.assertNull(encontrado);
    }

    // Teste 3: salva e consulta usuário pelo ID
    @Test
    public void salvarEConsultarUsuario() {
        Usuario usuario = usuarioRepository.save(
                criarUsuario("salvar@email.com", "usuario2", "senha123"));

        Usuario encontrado =
                usuarioRepository.findById(usuario.getId()).orElse(null);

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("salvar@email.com", encontrado.getEmail());
    }

    // Teste 4: busca usuário pelas credenciais
    @Test
    public void buscarLogin() {
        usuarioRepository.save(
                criarUsuario("login@email.com", "usuario3", "senha123"));

        Usuario encontrado =
                usuarioRepository.buscarLogin("usuario3", "senha123");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("login@email.com", encontrado.getEmail());
    }
}
