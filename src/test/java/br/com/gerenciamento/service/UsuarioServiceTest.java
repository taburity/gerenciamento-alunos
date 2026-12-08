package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @MockBean
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuarioComEmailDuplicado() {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");

        when(usuarioRepository.findByEmail("teste@email.com"))
                .thenReturn(usuario);

        assertThrows(EmailExistsException.class, () -> {
            serviceUsuario.salvarUsuario(usuario);
        });
    }

    @Test
    public void salvarUsuarioComEmailNovo() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("novo@email.com");
        usuario.setUser("mika");
        usuario.setSenha("123456");

        when(usuarioRepository.findByEmail("novo@email.com"))
                .thenReturn(null);

        serviceUsuario.salvarUsuario(usuario);

        verify(usuarioRepository).save(usuario);
    }

    @Test
    public void loginUsuarioExistente() {
        Usuario usuario = new Usuario();
        usuario.setUser("mika");

        when(usuarioRepository.buscarLogin("mika", "123456"))
                .thenReturn(usuario);

        Usuario resultado = serviceUsuario.loginUser("mika", "123456");

        assertNotNull(resultado);
        assertEquals("mika", resultado.getUser());
    }

    @Test
    public void loginUsuarioInexistente() {
        when(usuarioRepository.buscarLogin("inexistente", "123456"))
                .thenReturn(null);

        Usuario resultado =
                serviceUsuario.loginUser("inexistente", "123456");

        assertNull(resultado);
    }
}