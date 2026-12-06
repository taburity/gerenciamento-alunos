package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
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
public class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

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
    public void naoDeveSalvarDoisUsuariosComMesmoEmail() throws Exception {
        String mesmoEmail = "ivieri.gomes@gmail.com";

        Usuario usuario1 = criarUsuario(mesmoEmail, "Ivieri", "superSenha");
        Usuario usuario2 = criarUsuario(mesmoEmail, "Manoel Gomes", "superSenhaGomes");

        serviceUsuario.salvarUsuario(usuario1);
        Assert.assertThrows(EmailExistsException.class, () -> serviceUsuario.salvarUsuario(usuario2));
    }

    @Test
    public void deveSalvarSenhaCriptografada() throws Exception {
        Usuario usuario = criarUsuario();

        String senhaNormal = usuario.getSenha();

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNotEquals(senhaNormal, usuario.getSenha());
    }

    @Test
    public void deveRetornarMesmoUsuarioUsandoSeuLogin() throws Exception {
        Usuario usuario = criarUsuario();

        serviceUsuario.salvarUsuario(usuario);

        String user = usuario.getUser();
        String senha = usuario.getSenha();

        Assert.assertEquals(usuario, serviceUsuario.loginUser(user, senha));
    }

    @Test
    public void deveRetornarNullQuandoLoginForIncorreto() throws Exception {
        Usuario usuario = criarUsuario();

        serviceUsuario.salvarUsuario(usuario);

        Assert.assertNull(serviceUsuario.loginUser("Manoel Gomes", "senhaSuperGomes"));
    }
}
