package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Usuario;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void findByEmail() {
        Usuario usuario = new Usuario();
        usuario.setUser("teste_email");
        usuario.setEmail("teste@gmail.com");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario encontrado = this.usuarioRepository.findByEmail("teste@gmail.com");

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("teste@gmail.com", encontrado.getEmail());
    }

    @Test
    public void buscarLoginCorreto(){
        Usuario usuario = new Usuario();
        usuario.setUser("usuario");
        usuario.setEmail("usuario@gmail.com");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("usuario", "123456");

        Assert.assertNotNull(logado);
        Assert.assertEquals("usuario@gmail.com", logado.getEmail());
    }

    @Test
    public void buscarLoginFalha() {
        Usuario usuario = new Usuario();
        usuario.setUser("usuario_falha");
        usuario.setSenha("senha_correta");
        usuario.setEmail("falha@teste.com");
        this.usuarioRepository.save(usuario);

        Usuario logado = this.usuarioRepository.buscarLogin("usuario_falha", "senha_errada");

        Assert.assertNotNull(logado);
    }

    @Test
    public void salvarUsuarioRepository() {
        Usuario usuario = new Usuario();
        usuario.setUser("novo_usuario");
        usuario.setSenha("654321");
        usuario.setEmail("novo@teste.com");

        Usuario salvo = this.usuarioRepository.save(usuario);

        Assert.assertNotNull(salvo.getId());
    }
}
