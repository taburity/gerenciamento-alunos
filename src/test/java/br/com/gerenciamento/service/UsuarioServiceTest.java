package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ServiceUsuario serviceUsuario;

    @Test
    void salvarUsuarioDeveCriptografarSenhaAntesDeSalvar() throws Exception {
        Usuario usuario = criarUsuario("maria", "maria@email.com", "senha123");
        when(usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(null);

        serviceUsuario.salvarUsuario(usuario);

        assertNotEquals("senha123", usuario.getSenha());
        assertEquals(Util.md5("senha123"), usuario.getSenha());
        verify(usuarioRepository).save(usuario);
    }

    @Test
    void salvarUsuarioDeveLancarExcecaoQuandoEmailJaExiste() {
        Usuario usuario = criarUsuario("joao", "joao@email.com", "segredo");
        when(usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(new Usuario());

        assertThrows(EmailExistsException.class, () -> serviceUsuario.salvarUsuario(usuario));

        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void salvarUsuarioDeveConsultarEmailAntesDePersistir() throws Exception {
        Usuario usuario = criarUsuario("ana", "ana@email.com", "senha456");
        when(usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(null);

        serviceUsuario.salvarUsuario(usuario);

        verify(usuarioRepository).findByEmail("ana@email.com");
    }

    @Test
    void loginUserDeveRetornarUsuarioEncontradoPeloRepositorio() {
        Usuario usuario = criarUsuario("pedro", "pedro@email.com", "hash");
        when(usuarioRepository.buscarLogin("pedro", "hash")).thenReturn(usuario);

        Usuario resultado = serviceUsuario.loginUser("pedro", "hash");

        assertSame(usuario, resultado);
        verify(usuarioRepository).buscarLogin("pedro", "hash");
    }

    private Usuario criarUsuario(String user, String email, String senha) {
        Usuario usuario = new Usuario();
        usuario.setUser(user);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        return usuario;
    }
}
