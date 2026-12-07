package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.repository.UsuarioRepository;
import br.com.gerenciamento.util.Util;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@AutoConfigureTestDatabase
@SpringBootTest
@Transactional
class UsuarioServiceTest {

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario novoUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuario;
    }

    @Test
    void salvarUsuario_emailDuplicado_lancaEmailExistsException() throws Exception {
        Usuario primeiro = novoUsuario("junit.duplicado@teste.com", "primeiro", "senha123");
        Usuario segundo = novoUsuario("junit.duplicado@teste.com", "segundo", "outraSenha");

        serviceUsuario.salvarUsuario(primeiro);

        assertThrows(EmailExistsException.class, () -> serviceUsuario.salvarUsuario(segundo));
    }

    @Test
    void salvarUsuario_valido_persisteUsuario() throws Exception {
        Usuario usuario = novoUsuario("junit.valido@teste.com", "valido", "senha123");

        serviceUsuario.salvarUsuario(usuario);

        assertNotNull(usuario.getId());
        Usuario salvo = usuarioRepository.findByEmail("junit.valido@teste.com");
        assertNotNull(salvo);
        assertEquals("valido", salvo.getUser());
    }

    @Test
    void salvarUsuario_criptografaSenhaComMd5() throws Exception {
        Usuario usuario = novoUsuario("junit.cripto@teste.com", "cripto", "senha123");

        serviceUsuario.salvarUsuario(usuario);

        Usuario salvo = usuarioRepository.findByEmail("junit.cripto@teste.com");
        assertNotEquals("senha123", salvo.getSenha());
        assertEquals(Util.md5("senha123"), salvo.getSenha());
    }

    @Test
    void loginUser_credenciaisValidas_retornaUsuario() throws Exception {
        serviceUsuario.salvarUsuario(novoUsuario("junit.login@teste.com", "logado", "abc123"));

        Usuario retorno = serviceUsuario.loginUser("logado", Util.md5("abc123"));

        assertNotNull(retorno);
        assertEquals("junit.login@teste.com", retorno.getEmail());
    }

    @Test
    void loginUser_senhaIncorreta_retornaNull() throws Exception {
        serviceUsuario.salvarUsuario(novoUsuario("junit.errada@teste.com", "errada", "abc123"));

        Usuario retorno = serviceUsuario.loginUser("errada", Util.md5("senhaErrada"));

        assertNull(retorno);
    }
}
