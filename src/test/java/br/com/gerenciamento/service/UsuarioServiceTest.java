package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ServiceUsuario serviceUsuario;

    @Test
    void deveLancarEmailExistsExceptionQuandoEmailJaCadastrado() {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "senha");
        when(usuarioRepository.findByEmail("teste@teste.com")).thenReturn(new Usuario());

        EmailExistsException exception = assertThrows(
                EmailExistsException.class,
                () -> serviceUsuario.salvarUsuario(usuario)
        );

        assertTrue(exception.getMessage().contains("Este email já esta cadastrado"));
        verify(usuarioRepository).findByEmail("teste@teste.com");
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    void deveSalvarUsuarioComSucesso() throws Exception {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "senha");
        when(usuarioRepository.findByEmail("teste@teste.com")).thenReturn(null);

        assertDoesNotThrow(() -> serviceUsuario.salvarUsuario(usuario));

        verify(usuarioRepository).findByEmail("teste@teste.com");
        verify(usuarioRepository).save(argThat(savedUsuario ->
                savedUsuario != null
                        && savedUsuario.getEmail().equals("teste@teste.com")
                        && !savedUsuario.getSenha().equals("senha")
        ));
    }

    @Test
    void deveRetornarUsuarioAoLogarComCredenciaisValidas() {
        Usuario usuario = criarUsuario("teste@teste.com", "teste", "hash-senha");
        when(usuarioRepository.buscarLogin("teste", "hash-senha")).thenReturn(usuario);

        Usuario resultado = serviceUsuario.loginUser("teste", "hash-senha");

        assertNotNull(resultado);
        assertEquals("teste", resultado.getUser());
        verify(usuarioRepository).buscarLogin("teste", "hash-senha");
    }

    @Test
    void deveRetornarNullQuandoCredenciaisInvalidas() {
        when(usuarioRepository.buscarLogin("teste", "senhaIncorreta")).thenReturn(null);

        Usuario resultado = serviceUsuario.loginUser("teste", "senhaIncorreta");

        assertNull(resultado);
        verify(usuarioRepository).buscarLogin("teste", "senhaIncorreta");
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }
}
