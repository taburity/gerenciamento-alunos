package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void deveRetornarUsuarioQuandoCredenciaisForemValidas() {
        Usuario usuario = criarESalvarUsuario("ana@email.com", "ana", "senha123");

        Usuario resultado = usuarioRepository.buscarLogin("ana", "senha123");

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(usuario.getId());
        assertThat(resultado.getUser()).isEqualTo("ana");
    }

    @Test
    void deveRetornarNullQuandoEmailForInvalidoNoLogin() {
        criarESalvarUsuario("bruno@email.com", "bruno", "senha123");

        Usuario resultado = usuarioRepository.buscarLogin("usuarioInvalido", "senha123");

        assertThat(resultado).isNull();
    }

    @Test
    void deveRetornarNullQuandoSenhaForInvalidaNoLogin() {
        criarESalvarUsuario("carla@email.com", "carla", "senha123");

        Usuario resultado = usuarioRepository.buscarLogin("carla", "senhaInvalida");

        assertThat(resultado).isNull();
    }

    @Test
    void deveRetornarNullQuandoUsuarioNaoExistir() {
        criarESalvarUsuario("daniel@email.com", "daniel", "senha123");

        Usuario resultado = usuarioRepository.buscarLogin("usuarioInexistente", "senhaInexistente");

        assertThat(resultado).isNull();
    }

    @Test
    void deveBuscarUsuarioPorEmail() {
        Usuario usuario = criarESalvarUsuario("elaine@email.com", "elaine", "senha123");

        Usuario resultado = usuarioRepository.findByEmail("elaine@email.com");

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(usuario.getId());
        assertThat(resultado.getEmail()).isEqualTo("elaine@email.com");
    }

    private Usuario criarESalvarUsuario(String email, String user, String senha) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setUser(user);
        usuario.setSenha(senha);
        return usuarioRepository.saveAndFlush(usuario);
    }
}
