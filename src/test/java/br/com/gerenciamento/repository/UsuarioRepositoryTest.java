package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Before
    public void limparBanco() {
        usuarioRepository.deleteAll();
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    //  e-mail cadastrado retorna o usuário e e-mail inexistente retorna null
    @Test
    public void findByEmailRetornaUsuarioEsperadoENullParaInexistente() {
        usuarioRepository.save(criarUsuario("teste@email.com", "userteste", "1234"));

        Usuario encontrado = usuarioRepository.findByEmail("teste@email.com");
        Usuario inexistente = usuarioRepository.findByEmail("naoexiste@email.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("teste@email.com", encontrado.getEmail());
        Assert.assertEquals("userteste", encontrado.getUser());
        Assert.assertNull(inexistente);
    }

    @Test
    public void saveGeraIdEPersisteUsuario() {
        Usuario salvo = usuarioRepository.save(criarUsuario("novo@email.com", "novouser", "senha123"));

        Assert.assertNotNull(salvo.getId());
        Assert.assertTrue(usuarioRepository.findById(salvo.getId()).isPresent());
    }

    @Test
    public void buscarLoginComCredenciaisCorretasRetornaUsuario() {
        usuarioRepository.save(criarUsuario("credenciais.corretas@email.com", "loginuser", "1111"));

        Usuario retorno = usuarioRepository.buscarLogin("loginuser", "1111");

        Assert.assertNotNull(retorno);
        Assert.assertEquals("credenciais.corretas@email.com", retorno.getEmail());
    }

    @Test
    public void buscarLoginComSenhaErradaRetornaNull() {
        usuarioRepository.save(criarUsuario("senhaErrada@email.com", "erroUser", "senha0011"));

        Usuario retorno = usuarioRepository.buscarLogin("userErro", "senha4040");

        Assert.assertNull(retorno);
    }

    @Test
    public void deleteByIdRemoveUsuario() {
        Usuario salvo = usuarioRepository.save(criarUsuario("delete@email.com", "deleteuser", "senha123"));

        usuarioRepository.deleteById(salvo.getId());

        Optional<Usuario> retorno = usuarioRepository.findById(salvo.getId());
        Assert.assertFalse(retorno.isPresent());
    }
}
