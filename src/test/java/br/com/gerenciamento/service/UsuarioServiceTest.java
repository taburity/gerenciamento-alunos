package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.CriptoExistsException;
import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.security.NoSuchAlgorithmException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @MockBean
    private UsuarioRepository usuarioRepository;

    @Test
    public void salvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("teste@email.com");
        usuario.setUser("usuario");
        usuario.setSenha("123");

        Mockito.when(usuarioRepository.findByEmail("teste@email.com"))
                .thenReturn(null);

        serviceUsuario.salvarUsuario(usuario);

        Mockito.verify(usuarioRepository, Mockito.times(1)).save(usuario);
        Assert.assertNotEquals("123", usuario.getSenha()); //testando senha criptografada
    }

    @Test(expected = EmailExistsException.class)
    public void salvarUsuarioComEmailExistente() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("email@existe.com");
        usuario.setSenha("123");

        Mockito.when(usuarioRepository.findByEmail("email@existe.com"))
                .thenReturn(new Usuario());//mocka retorno de um usuario

        serviceUsuario.salvarUsuario(usuario);
    }

    @Test(expected = CriptoExistsException.class)
    public void salvarUsuarioErroCriptografia() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setEmail("email@novo.com");
        usuario.setSenha("123");

        Mockito.when(usuarioRepository.findByEmail("email@novo.com"))
                .thenReturn(null);

        try (MockedStatic<Util> utilMock = Mockito.mockStatic(Util.class)) {
            utilMock.when(() -> Util.md5("123"))
                    .thenThrow(new NoSuchAlgorithmException());//mocka exception na criptografia

            serviceUsuario.salvarUsuario(usuario);
        }
    }

    @Test
    public void loginUser() {
        Usuario usuario = new Usuario();
        usuario.setUser("admin");
        usuario.setSenha("123");

        Mockito.when(usuarioRepository.buscarLogin("admin", "123"))
                .thenReturn(usuario);

        Usuario retorno = serviceUsuario.loginUser("admin", "123");

        Assert.assertNotNull(retorno);//para garantir que não e nulo
        Assert.assertEquals("admin", retorno.getUser());
    }

}
