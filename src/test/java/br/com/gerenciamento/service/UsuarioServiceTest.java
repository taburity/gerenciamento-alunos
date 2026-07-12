package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ServiceUsuario serviceUsuario;

    @Test
    void deveSalvarUsuarioQuandoEmailNaoExistir() throws Exception {
        Usuario usuario = criarUsuario("maria@email.com", "maria", "123456");
        when(usuarioRepository.findByEmail("maria@email.com")).thenReturn(null);

        serviceUsuario.salvarUsuario(usuario);

        verify(usuarioRepository, times(1)).findByEmail("maria@email.com");
        verify(usuarioRepository, times(1)).save(usuario);
    }

    @Test
    void deveLancarEmailExistsExceptionQuandoEmailJaExistir() {
        Usuario usuario = criarUsuario("repetido@email.com", "novo", "123456");
        Usuario usuarioExistente = criarUsuario("repetido@email.com", "existente", "654321");
        when(usuarioRepository.findByEmail("repetido@email.com")).thenReturn(usuarioExistente);

        EmailExistsException exception = assertThrows(EmailExistsException.class,
                () -> serviceUsuario.salvarUsuario(usuario));

        assertEquals("Este email já esta cadastrado: repetido@email.com", exception.getMessage());
        verify(usuarioRepository, times(1)).findByEmail("repetido@email.com");
        verify(usuarioRepository, never()).save(usuario);
    }

    @Test
    void deveCriptografarSenhaAntesDeSalvarUsuario() throws Exception {
        Usuario usuario = criarUsuario("joao@email.com", "joao", "123456");
        when(usuarioRepository.findByEmail("joao@email.com")).thenReturn(null);
        ArgumentCaptor<Usuario> usuarioCaptor = ArgumentCaptor.forClass(Usuario.class);

        serviceUsuario.salvarUsuario(usuario);

        verify(usuarioRepository).save(usuarioCaptor.capture());
        assertNotEquals("123456", usuarioCaptor.getValue().getSenha());
        assertEquals(Util.md5("123456"), usuarioCaptor.getValue().getSenha());
    }

    @Test
    void deveDelegarLoginParaRepository() {
        Usuario usuario = criarUsuario("ana@email.com", "ana", "senhaCriptografada");
        when(usuarioRepository.buscarLogin("ana", "senhaCriptografada")).thenReturn(usuario);

        Usuario resultado = serviceUsuario.loginUser("ana", "senhaCriptografada");

        assertSame(usuario, resultado);
        verify(usuarioRepository, times(1)).buscarLogin("ana", "senhaCriptografada");
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }
}
