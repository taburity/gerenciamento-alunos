package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Before;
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

    @Before
    public void limparBanco() {
        this.usuarioRepository.deleteAll();
    }

    private Usuario salvarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return this.usuarioRepository.save(usuario);
    }

    @Test
    public void findByEmailRetornaUsuarioCadastradoENullParaInexistente() {
        Usuario salvo = salvarUsuario("existe@teste.com", "existe", "hash123");

        Usuario encontrado = this.usuarioRepository.findByEmail("existe@teste.com");
        Assert.assertNotNull(encontrado);
        Assert.assertEquals(salvo.getId(), encontrado.getId());
        Assert.assertEquals("existe@teste.com", encontrado.getEmail());

        Assert.assertNull(this.usuarioRepository.findByEmail("naoexiste@teste.com"));
    }

    @Test
    public void saveGeraIdEPersisteCampos() {
        Usuario salvo = salvarUsuario("campos@teste.com", "campos", "hash123");

        Assert.assertNotNull(salvo.getId());
        Usuario recuperado = this.usuarioRepository.findById(salvo.getId()).get();
        Assert.assertEquals("campos", recuperado.getUser());
        Assert.assertEquals("hash123", recuperado.getSenha());
    }

    @Test
    public void buscarLoginComCredenciaisCorretasRetornaUsuario() {
        Usuario salvo = salvarUsuario("login@teste.com", "loginUser", "hash123");

        Usuario resultado = this.usuarioRepository.buscarLogin("loginUser", "hash123");

        Assert.assertNotNull(resultado);
        Assert.assertEquals(salvo.getId(), resultado.getId());
    }

    @Test
    public void buscarLoginComSenhaIncorretaRetornaNull() {
        salvarUsuario("login2@teste.com", "loginUser2", "hash123");

        Assert.assertNull(this.usuarioRepository.buscarLogin("loginUser2", "outraSenha"));
    }
}
