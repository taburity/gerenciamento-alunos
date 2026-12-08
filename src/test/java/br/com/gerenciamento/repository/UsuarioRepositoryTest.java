package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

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
        return usuarioRepository.save(usuario);
    }

    @Test
    public void buscarUsuarioPorId() {
        Usuario usuario = criarUsuario("teste@email.com", "mika", "123456");

        Usuario encontrado = usuarioRepository.findById(usuario.getId()).orElse(null);

        assertNotNull(encontrado);
        assertEquals("mika", encontrado.getUser());
    }

    @Test
    public void buscarUsuarioPorEmailExistente() {
        criarUsuario("teste@email.com", "mika", "123456");

        Usuario encontrado = usuarioRepository.findByEmail("teste@email.com");

        assertNotNull(encontrado);
        assertEquals("mika", encontrado.getUser());
    }

    @Test
    public void buscarUsuarioPorEmailInexistente() {
        Usuario encontrado = usuarioRepository.findByEmail("naoexiste@email.com");

        assertNull(encontrado);
    }

    @Test
    public void buscarUsuarioPorLogin() {
        criarUsuario("teste@email.com", "mika", "123456");

        Usuario encontrado = usuarioRepository.buscarLogin("mika", "123456");

        assertNotNull(encontrado);
        assertEquals("teste@email.com", encontrado.getEmail());
    }
}