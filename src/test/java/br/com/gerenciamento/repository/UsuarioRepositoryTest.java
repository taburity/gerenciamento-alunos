
package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UsuarioRepositoryTest {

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
    void findByEmail_emailCadastrado_retornaUsuarioEsperado() {
        Usuario salvo = usuarioRepository.save(novoUsuario("maria@teste.com", "maria", "123"));

        Usuario encontrado = usuarioRepository.findByEmail("maria@teste.com");

        assertNotNull(encontrado);
        assertEquals(salvo.getId(), encontrado.getId());
        assertEquals("maria", encontrado.getUser());
    }

    @Test
    void findByEmail_emailInexistente_retornaNull() {
        usuarioRepository.save(novoUsuario("maria@teste.com", "maria", "123"));

        assertNull(usuarioRepository.findByEmail("naoexiste@teste.com"));
    }

    @Test
    void buscarLogin_credenciaisCorretas_retornaUsuario() {
        usuarioRepository.save(novoUsuario("joao@teste.com", "joao", "hashDaSenha"));

        Usuario encontrado = usuarioRepository.buscarLogin("joao", "hashDaSenha");

        assertNotNull(encontrado);
        assertEquals("joao@teste.com", encontrado.getEmail());
    }

    @Test
    void buscarLogin_senhaErrada_retornaNull() {
        usuarioRepository.save(novoUsuario("joao@teste.com", "joao", "hashDaSenha"));

        assertNull(usuarioRepository.buscarLogin("joao", "outraSenha"));
    }

    @Test
    void save_geraIdEPersisteUsuario() {
        Usuario salvo = usuarioRepository.save(novoUsuario("ana@teste.com", "anaa", "123"));

        assertNotNull(salvo.getId());
        assertTrue(usuarioRepository.findById(salvo.getId()).isPresent());
    }
}