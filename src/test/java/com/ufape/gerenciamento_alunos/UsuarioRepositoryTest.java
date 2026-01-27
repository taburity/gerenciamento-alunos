package com.ufape.gerenciamento_alunos.service;

import com.ufape.gerenciamento_alunos.model.Usuario;
import com.ufape.gerenciamento_alunos.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste Unitário #4: UsuarioRepositoryTest
 * Testa as operações do repositório de usuários
 */
@DataJpaTest
@DisplayName("Testes Unitários - UsuarioRepository")
class UsuarioRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setUsername("professor");
        usuario.setSenha("senha789");
        usuario.setEmail("professor@ufape.edu.br");
        usuario.setPerfil("PROFESSOR");
    }

    @Test
    @DisplayName("Deve salvar um usuário no banco de dados")
    void deveSalvarUsuarioNoBancoDeDados() {
        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        assertNotNull(usuarioSalvo.getId());
        assertEquals("professor", usuarioSalvo.getUsername());
        assertEquals("senha789", usuarioSalvo.getSenha());
    }

    @Test
    @DisplayName("Deve encontrar usuário por username")
    void deveEncontrarUsuarioPorUsername() {
        entityManager.persist(usuario);
        entityManager.flush();

        Optional<Usuario> resultado = usuarioRepository.findByUsername("professor");

        assertTrue(resultado.isPresent());
        assertEquals("professor", resultado.get().getUsername());
        assertEquals("professor@ufape.edu.br", resultado.get().getEmail());
    }

    @Test
    @DisplayName("Deve retornar vazio ao buscar username inexistente")
    void deveRetornarVazioAoBuscarUsernameInexistente() {
        Optional<Usuario> resultado = usuarioRepository.findByUsername("usuarioInexistente");

        assertFalse(resultado.isPresent());
    }

    @Test
    @DisplayName("Deve verificar se username existe")
    void deveVerificarSeUsernameExiste() {
        entityManager.persist(usuario);
        entityManager.flush();

        boolean existe = usuarioRepository.existsByUsername("professor");

        assertTrue(existe);
    }

    @Test
    @DisplayName("Deve retornar false para username inexistente")
    void deveRetornarFalseParaUsernameInexistente() {
        boolean existe = usuarioRepository.existsByUsername("usuarioInexistente");

        assertFalse(existe);
    }

    @Test
    @DisplayName("Deve listar todos os usuários")
    void deveListarTodosOsUsuarios() {
        Usuario usuario2 = new Usuario();
        usuario2.setUsername("aluno");
        usuario2.setSenha("senha000");
        usuario2.setEmail("aluno@ufape.edu.br");
        usuario2.setPerfil("ALUNO");

        entityManager.persist(usuario);
        entityManager.persist(usuario2);
        entityManager.flush();

        List<Usuario> usuarios = usuarioRepository.findAll();

        assertEquals(2, usuarios.size());
    }

    @Test
    @DisplayName("Deve buscar usuário por ID")
    void deveBuscarUsuarioPorId() {
        Usuario usuarioSalvo = entityManager.persist(usuario);
        entityManager.flush();

        Optional<Usuario> resultado = usuarioRepository.findById(usuarioSalvo.getId());

        assertTrue(resultado.isPresent());
        assertEquals("professor", resultado.get().getUsername());
    }

    @Test
    @DisplayName("Deve deletar usuário do banco de dados")
    void deveDeletarUsuarioDoBancoDeDados() {
        Usuario usuarioSalvo = entityManager.persist(usuario);
        entityManager.flush();
        Long id = usuarioSalvo.getId();

        usuarioRepository.deleteById(id);
        Optional<Usuario> resultado = usuarioRepository.findById(id);

        assertFalse(resultado.isPresent());
    }

    @Test
    @DisplayName("Deve atualizar dados do usuário")
    void deveAtualizarDadosDoUsuario() {
        Usuario usuarioSalvo = entityManager.persist(usuario);
        entityManager.flush();

        usuarioSalvo.setEmail("professor.novo@ufape.edu.br");
        usuarioSalvo.setPerfil("COORDENADOR");
        Usuario usuarioAtualizado = usuarioRepository.save(usuarioSalvo);

        assertEquals("professor.novo@ufape.edu.br", usuarioAtualizado.getEmail());
        assertEquals("COORDENADOR", usuarioAtualizado.getPerfil());
    }

    @Test
    @DisplayName("Deve garantir unicidade do username")
    void deveGarantirUnicidadeDoUsername() {
        entityManager.persist(usuario);
        entityManager.flush();

        Usuario usuarioDuplicado = new Usuario();
        usuarioDuplicado.setUsername("professor");
        usuarioDuplicado.setSenha("outraSenha");
        usuarioDuplicado.setEmail("outro@ufape.edu.br");

        assertThrows(Exception.class, () -> {
            usuarioRepository.save(usuarioDuplicado);
            entityManager.flush();
        });
    }

    @Test
    @DisplayName("Deve permitir múltiplos usuários com emails diferentes")
    void devePermitirMultiplosUsuariosComEmailsDiferentes() {
        Usuario usuario2 = new Usuario();
        usuario2.setUsername("coordenador");
        usuario2.setSenha("senha111");
        usuario2.setEmail("coordenador@ufape.edu.br");
        usuario2.setPerfil("COORDENADOR");

        usuarioRepository.save(usuario);
        usuarioRepository.save(usuario2);
        List<Usuario> usuarios = usuarioRepository.findAll();

        assertEquals(2, usuarios.size());
    }
}