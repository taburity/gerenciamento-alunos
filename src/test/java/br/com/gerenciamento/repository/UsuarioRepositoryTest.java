package br.com.gerenciamento.repository;

import br.com.gerenciamento.exception.CriptoExistsException;
import br.com.gerenciamento.model.Usuario;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.experimental.theories.suppliers.TestedOn;
import org.junit.jupiter.api.BeforeAll;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    UsuarioRepository usuarioRepository;

    public Usuario CriarUsuario(Long id, String nome, String email, String senha){
        Usuario usuario = new Usuario();
        usuario.setUser(nome);
        usuario.setEmail(email);
        usuario.setSenha(senha);
        usuario.setId(id);

        return usuario;
    }

    @Test(expected = ConstraintViolationException.class)
    public void testSalvarUsuarioNomeInvalido(){
        usuarioRepository.save(CriarUsuario(1L,"Pi", "Cosmere@gmail.com", "328891"));
    }

    @Test
    public void testLoginCorreto(){
        usuarioRepository.save(CriarUsuario(1L,"Hoid", "Cosmere@gmail.com", "328891"));
        Usuario user = usuarioRepository.buscarLogin("Hoid","328891");

        Assert.assertEquals("Hoid", user.getUser());
        Assert.assertEquals("Cosmere@gmail.com", user.getEmail());
    }

    @Test
    public void testLoginSenhaIncorreta(){
        usuarioRepository.save(CriarUsuario(1L,"Eshonai", "SingEchonai@gmail.com", "539771"));
        Usuario user = usuarioRepository.buscarLogin("Eshonai","539777");

        Assert.assertNull(user);
    }

    @Test
    public void testFindByEmailSucesso(){
        usuarioRepository.save(CriarUsuario(1L,"Emerson", "emerson.maraujo@gmail.ufape.edu.br", "123456"));

        Usuario usuarioRetorno = usuarioRepository.findByEmail("emerson.maraujo@gmail.ufape.edu.br");
        Assert.assertEquals("Emerson", usuarioRetorno.getUser());
    }

    @Test
    public void testFindByEmailFail(){
        usuarioRepository.save(CriarUsuario(1L, "NaoNulo", "emailnaonulo@gmail.com", "123456"));
        Usuario usuarioRetorno = usuarioRepository.findByEmail("emailnulo@gmail.com");

        Assert.assertNull(usuarioRetorno);
    }
}
