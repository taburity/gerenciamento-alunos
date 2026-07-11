package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void deveBuscarLoginComCredenciaisValidas() {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "senha123");
        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.buscarLogin("teste", "senha123");

        assertNotNull(resultado);
        assertEquals("teste", resultado.getUser());
        assertEquals("teste@teste.com", resultado.getEmail());
    }

    @Test
    void deveSalvarUsuario() {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "senha123");

        Usuario salvo = usuarioRepository.save(usuario);

        assertNotNull(salvo.getId());
        assertTrue(usuarioRepository.findById(salvo.getId()).isPresent());
    }

    @Test
    void deveBuscarUsuarioPorEmail() {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "senha123");
        usuarioRepository.save(usuario);

        Usuario resultado = usuarioRepository.findByEmail("teste@teste.com");

        assertNotNull(resultado);
        assertEquals("teste@teste.com", resultado.getEmail());
    }

    @Test
    void deveDeletarUsuarioPorId() {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "senha123");
        Usuario salvo = usuarioRepository.save(usuario);

        usuarioRepository.deleteById(salvo.getId());

        assertFalse(usuarioRepository.findById(salvo.getId()).isPresent());
    }

    private Usuario criarUsuario(String email, String usuarioLogin, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(usuarioLogin);
        usuario.setSenha(senha);
        return usuario;
    }
}
