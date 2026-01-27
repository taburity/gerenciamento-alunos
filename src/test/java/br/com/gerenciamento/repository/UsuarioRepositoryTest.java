package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuarioComDadosValidosDeveFuncionar() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@gmail.com");
        usuario.setUser("joaosilva");
        usuario.setSenha("senha123");

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        assertNotNull(usuarioSalvo.getId());
        assertEquals("teste@gmail.com", usuarioSalvo.getEmail());
        assertEquals("joaosilva", usuarioSalvo.getUser());
        assertEquals("senha123", usuarioSalvo.getSenha());
    }

    @Test
    public void buscarUsuarioPorEmailDeveRetornarUsuarioCorreto() {
        Usuario usuario = new Usuario();
        usuario.setEmail("maria@gmail.com");
        usuario.setUser("maria");
        usuario.setSenha("senha456");
        usuarioRepository.save(usuario);

        Usuario usuarioEncontrado = usuarioRepository.findByEmail("maria@gmail.com");

        assertNotNull(usuarioEncontrado);
        assertEquals("maria@gmail.com", usuarioEncontrado.getEmail());
        assertEquals("maria", usuarioEncontrado.getUser());
    }

    @Test
    public void buscarUsuarioPorEmailInexistenteDeveRetornarNull() {
        Usuario usuario = new Usuario();
        usuario.setEmail("existente@gmail.com");
        usuario.setUser("usuario");
        usuario.setSenha("senha");
        usuarioRepository.save(usuario);

        Usuario usuarioNaoEncontrado = usuarioRepository.findByEmail("naoexiste@gmail.com");

        assertNull(usuarioNaoEncontrado);
    }

    @Test
    public void atualizarUsuarioDeveAlterarDadosCorretamente() {
        Usuario usuario = new Usuario();
        usuario.setEmail("original@gmail.com");
        usuario.setUser("useroriginal");
        usuario.setSenha("senhaoriginal");
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        usuarioSalvo.setUser("useratualizado");
        usuarioSalvo.setSenha("novasenha");
        Usuario usuarioAtualizado = usuarioRepository.save(usuarioSalvo);

        assertEquals(usuarioSalvo.getId(), usuarioAtualizado.getId());
        assertEquals("original@gmail.com", usuarioAtualizado.getEmail());
        assertEquals("useratualizado", usuarioAtualizado.getUser());
        assertEquals("novasenha", usuarioAtualizado.getSenha());
    }
}