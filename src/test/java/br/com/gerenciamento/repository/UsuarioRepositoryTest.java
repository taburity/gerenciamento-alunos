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

    private Usuario novoUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    public void findByEmailExistenteRetornaUsuarioEsperado() {
        usuarioRepository.save(novoUsuario("joao.silva@ufape.edu.br", "joaosilva", "hash123"));

        Usuario encontrado = usuarioRepository.findByEmail("joao.silva@ufape.edu.br");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("joaosilva", encontrado.getUser());
    }

    @Test
    public void findByEmailInexistenteRetornaNull() {
        Usuario encontrado = usuarioRepository.findByEmail("inexistente@ufape.edu.br");
        Assert.assertNull(encontrado);
    }

    @Test
    public void buscarLoginComUsuarioESenhaValidos() {
        usuarioRepository.save(novoUsuario("marina.souza@ufape.edu.br", "marinasouza", "senhaHash"));

        Usuario logado = usuarioRepository.buscarLogin("marinasouza", "senhaHash");
        Assert.assertNotNull(logado);
        Assert.assertEquals("marina.souza@ufape.edu.br", logado.getEmail());
    }

    @Test
    public void buscarLoginComSenhaIncorretaRetornaNull() {
        usuarioRepository.save(novoUsuario("paulo.lima@ufape.edu.br", "paulolima", "senhaCorreta"));

        Usuario logado = usuarioRepository.buscarLogin("paulolima", "senhaErrada");
        Assert.assertNull(logado);
    }
}