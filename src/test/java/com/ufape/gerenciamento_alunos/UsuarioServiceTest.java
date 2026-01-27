package com.ufape.gerenciamento_alunos.service;

import com.ufape.gerenciamento_alunos.model.Usuario;
import com.ufape.gerenciamento_alunos.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Teste Unitário #2: UsuarioServiceTest
 * Testa as funcionalidades do serviço de gerenciamento de usuários
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes Unitários - UsuarioService")
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("admin");
        usuario.setSenha("senha123");
        usuario.setEmail("admin@ufape.edu.br");
        usuario.setPerfil("ADMINISTRADOR");
    }

    @Test
    @DisplayName("Deve salvar um usuário com sucesso")
    void deveSalvarUsuarioComSucesso() {
        when(usuarioRepository.existsByUsername(anyString())).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario resultado = usuarioService.salvarUsuario(usuario);

        assertNotNull(resultado);
        assertEquals("admin", resultado.getUsername());
        assertEquals("senha123", resultado.getSenha());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao salvar usuário com username vazio")
    void deveLancarExcecaoAoSalvarUsuarioComUsernameVazio() {
        usuario.setUsername("");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> usuarioService.salvarUsuario(usuario)
        );
        assertEquals("Username não pode ser vazio", exception.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao salvar usuário com username duplicado")
    void deveLancarExcecaoAoSalvarUsuarioComUsernameDuplicado() {
        when(usuarioRepository.existsByUsername(anyString())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> usuarioService.salvarUsuario(usuario)
        );
        assertEquals("Username já cadastrado", exception.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao salvar usuário com senha vazia")
    void deveLancarExcecaoAoSalvarUsuarioComSenhaVazia() {
        usuario.setSenha("");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> usuarioService.salvarUsuario(usuario)
        );
        assertEquals("Senha não pode ser vazia", exception.getMessage());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    @DisplayName("Deve listar todos os usuários")
    void deveListarTodosOsUsuarios() {
        Usuario usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setUsername("user");
        usuario2.setSenha("senha456");
        usuario2.setEmail("user@ufape.edu.br");

        List<Usuario> usuarios = Arrays.asList(usuario, usuario2);
        when(usuarioRepository.findAll()).thenReturn(usuarios);

        List<Usuario> resultado = usuarioService.listarTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar usuário por ID")
    void deveBuscarUsuarioPorId() {
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("admin", resultado.get().getUsername());
        verify(usuarioRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve buscar usuário por username")
    void deveBuscarUsuarioPorUsername() {
        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(usuario));

        Optional<Usuario> resultado = usuarioService.buscarPorUsername("admin");

        assertTrue(resultado.isPresent());
        assertEquals("admin", resultado.get().getUsername());
        verify(usuarioRepository, times(1)).findByUsername("admin");
    }

    @Test
    @DisplayName("Deve deletar usuário com sucesso")
    void deveDeletarUsuarioComSucesso() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);
        doNothing().when(usuarioRepository).deleteById(1L);

        assertDoesNotThrow(() -> usuarioService.deletarUsuario(1L));

        verify(usuarioRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar usuário inexistente")
    void deveLancarExcecaoAoDeletarUsuarioInexistente() {
        when(usuarioRepository.existsById(99L)).thenReturn(false);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> usuarioService.deletarUsuario(99L)
        );
        assertEquals("Usuário não encontrado", exception.getMessage());
        verify(usuarioRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Deve autenticar usuário com credenciais corretas")
    void deveAutenticarUsuarioComCredenciaisCorretas() {
        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(usuario));

        boolean resultado = usuarioService.autenticar("admin", "senha123");

        assertTrue(resultado);
        verify(usuarioRepository, times(1)).findByUsername("admin");
    }

    @Test
    @DisplayName("Deve falhar ao autenticar usuário com senha incorreta")
    void deveFalharAoAutenticarUsuarioComSenhaIncorreta() {
        when(usuarioRepository.findByUsername("admin")).thenReturn(Optional.of(usuario));

        boolean resultado = usuarioService.autenticar("admin", "senhaErrada");

        assertFalse(resultado);
        verify(usuarioRepository, times(1)).findByUsername("admin");
    }

    @Test
    @DisplayName("Deve falhar ao autenticar usuário inexistente")
    void deveFalharAoAutenticarUsuarioInexistente() {
        when(usuarioRepository.findByUsername("usuarioInexistente")).thenReturn(Optional.empty());

        boolean resultado = usuarioService.autenticar("usuarioInexistente", "senha123");

        assertFalse(resultado);
        verify(usuarioRepository, times(1)).findByUsername("usuarioInexistente");
    }
}