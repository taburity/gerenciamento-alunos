package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.CriptoExistsException;
import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

import java.security.NoSuchAlgorithmException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    @InjectMocks
    private ServiceUsuario service;

    @MockBean
    private UsuarioRepository repository;

    @MockBean
    private Util util;

    private Usuario usuario;
    private Usuario usuarioPersistido;

    @Before
    public void setup() {
        usuario = new Usuario();
        usuario.setEmail("admin@admin.com");
        usuario.setSenha("admin");
        usuario.setUser("Adm");

        usuarioPersistido = usuario;
        usuarioPersistido.setId(1L);
    }

    @Test
    public void salvarUsuario() throws Exception {
        Mockito
                .when(repository.findByEmail(usuario.getEmail()))
                .thenReturn(null);

        Mockito
                .when(repository.save(usuario))
                .thenReturn(usuarioPersistido);

        service.salvarUsuario(usuario);

        Assert.assertEquals(
                usuarioPersistido.getEmail().equals(usuario.getEmail()),
                true
        );

        Mockito.verify(repository, Mockito.times(1))
                .findByEmail(usuario.getEmail());
        Mockito.verify(repository, Mockito.times(1)).save(usuario);
    }

    @Test
    public void naoDeveSalvarUsuarioSeEmailEstiverEmUso() throws Exception {
        Mockito
                .when(repository.findByEmail(usuario.getEmail()))
                .thenReturn(usuarioPersistido);

        Assert.assertThrows(
                EmailExistsException.class,
                () -> service.salvarUsuario(usuario)
        );

        Mockito.verify(repository, Mockito.never()).save(usuario);
    }

    @Test
    public void naoDeveSalvarUsuarioSeNaoHouverAlgoritmoDeCriptografia() throws Exception {
        Mockito
                .when(repository.findByEmail(usuario.getEmail()))
                .thenReturn(null);

        try (MockedStatic<Util> utilMock = Mockito.mockStatic(Util.class)) {

            utilMock.when(() -> Util.md5(usuario.getSenha()))
                    .thenThrow(new NoSuchAlgorithmException());

            Assert.assertThrows(
                    CriptoExistsException.class,
                    () -> this.service.salvarUsuario(usuario)
            );

            utilMock.verify(() -> Util.md5(usuario.getSenha()), Mockito.times(1));
        }

        Mockito.verify(repository, Mockito.never()).save(usuario);
    }

    @Test
    public void deveRetornarUmUsuario() throws Exception {
        Mockito
                .when(repository.buscarLogin(usuario.getUser(),  usuario.getSenha()))
                .thenReturn(usuarioPersistido);

        var usuarioEncontrado = service.loginUser(usuario.getUser(),  usuario.getSenha());

        Assert.assertEquals(usuarioPersistido, usuarioEncontrado);
        Mockito.verify(repository, Mockito.times(1))
                .buscarLogin(usuario.getUser(),  usuario.getSenha());
    }

}
