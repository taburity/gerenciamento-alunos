package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario criarUsuario() {
        Usuario usuario = new Usuario();

        usuario.setEmail("ivieri.gomes@gmail.com");
        usuario.setUser("Ivieri");
        usuario.setSenha("senhaSuperForte");

        return usuario;
    }

    private Usuario criarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();

        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);

        return usuario;
    }

    @Test
    public void deveRetornarUsuarioCorrespondenteAoUsarSeuEmail() {
        Usuario usuario = criarUsuario("manoel.gomes@gmail.com", "Manoel", "superSenhaManoel");

        usuarioRepository.save(usuario);

        Assert.assertEquals(usuario, usuarioRepository.findByEmail(usuario.getEmail()));
        Assert.assertNull(usuarioRepository.findByEmail("ronaldinho@gmail.com"));
    }

    @Test
    public void deveRetornarUsuarioCorrespondentePeloLogin() {
        Usuario usuario = criarUsuario();

        usuarioRepository.save(usuario);

        Assert.assertEquals(usuario, usuarioRepository.buscarLogin(usuario.getUser(), usuario.getSenha()));
    }

    @Test
    public void deveRetornarNullUsandoSenhaErrada() {
        Usuario usuario = criarUsuario("manoel.gomes@gmail.com", "Manoel", "superSenhaManoel");

        usuarioRepository.save(usuario);

        Assert.assertNull(usuarioRepository.buscarLogin(usuario.getUser(), "superSenhaRonaldinho"));
    }

    @Test
    public void deveImpedirSalvarUsuarioComUserInvalido() {
        Usuario usuario = criarUsuario("manoel.gomes@gmail.com", "oi", "superSenha");

        Assert.assertThrows(ConstraintViolationException.class, () -> usuarioRepository.save(usuario));
    }
}
