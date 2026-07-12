package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ServiceUsuario serviceUsuario;

    @Test
    public void salvarUsuarioComSucesso() throws Exception {

        Usuario usuario = criarUsuario(
                "pedro@email.com",
                "pedro123",
                "123456"
        );

        when(usuarioRepository.findByEmail("pedro@email.com"))
                .thenReturn(null);

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertEquals(
                Util.md5("123456"),
                usuario.getSenha()
        );

        verify(usuarioRepository).findByEmail("pedro@email.com");
        verify(usuarioRepository).save(usuario);
    }

    @Test
    public void salvarUsuarioComEmailDuplicado() {

        Usuario usuarioExistente = criarUsuario(
                "duplicado@email.com",
                "usuario1",
                "123456"
        );

        Usuario novoUsuario = criarUsuario(
                "duplicado@email.com",
                "usuario2",
                "654321"
        );

        when(usuarioRepository.findByEmail("duplicado@email.com"))
                .thenReturn(usuarioExistente);

        Assert.assertThrows(
                EmailExistsException.class,
                () -> serviceUsuario.salvarUsuario(novoUsuario)
        );

        verify(usuarioRepository).findByEmail("duplicado@email.com");

        verify(usuarioRepository, never())
                .save(any(Usuario.class));
    }

    @Test
    public void loginUsuarioComCredenciaisValidas() {

        Usuario usuario = criarUsuario(
                "login@email.com",
                "pedro123",
                "senhaCriptografada"
        );

        when(usuarioRepository.buscarLogin(
                "pedro123",
                "senhaCriptografada"
        )).thenReturn(usuario);

        Usuario resultado = serviceUsuario.loginUser(
                "pedro123",
                "senhaCriptografada"
        );

        Assert.assertNotNull(resultado);
        Assert.assertEquals("pedro123", resultado.getUser());

        verify(usuarioRepository).buscarLogin(
                "pedro123",
                "senhaCriptografada"
        );
    }

    @Test
    public void loginUsuarioComCredenciaisInvalidas() {

        when(usuarioRepository.buscarLogin(
                "usuarioInvalido",
                "senhaInvalida"
        )).thenReturn(null);

        Usuario resultado = serviceUsuario.loginUser(
                "usuarioInvalido",
                "senhaInvalida"
        );

        Assert.assertNull(resultado);

        verify(usuarioRepository).buscarLogin(
                "usuarioInvalido",
                "senhaInvalida"
        );
    }


    private Usuario criarUsuario(
            String email,
            String user,
            String senha) {

        Usuario usuario = new Usuario();

        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);

        return usuario;
    }
}