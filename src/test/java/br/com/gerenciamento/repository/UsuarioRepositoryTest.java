package br.com.gerenciamento.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.model.Usuario;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository; 

    @Test
    public void salvarUsuarioComSucesso(){
        Usuario usuario = new Usuario(); 
        usuario.setId(1L);
        usuario.setEmail("Gusatvo@gmail.com");
        usuario.setUser("Gustavo");
        usuario.setSenha("123456");
        
        this.usuarioRepository.save(usuario);
        Assert.assertNotNull(usuario.getId()); 
    }

    @Test
    public void findByEmailRetornaNuloQuandoNaoExiste(){
        Usuario usuario = usuarioRepository.findByEmail("teste@email.com"); 
        Assert.assertNull(usuario); 
    }

    @Test
    public void findByEmailRetornaUsuario(){
        Usuario usuario = new Usuario(); 
        usuario.setId(2L);
        usuario.setEmail("Henrique@gmail.com");
        usuario.setUser("Henrique");
        usuario.setSenha("123456");
        this.usuarioRepository.save(usuario);

        Usuario email = usuarioRepository.findByEmail("Henrique@gmail.com");
        Assert.assertNotNull(email);
        Assert.assertEquals("Henrique@gmail.com", email.getEmail());  
    }

    @Test
    public void buscarLogin(){
        Usuario usuario = new Usuario(); 
        usuario.setId(1L);
        usuario.setEmail("Gusatvo@gmail.com");
        usuario.setUser("Gustavo");
        usuario.setSenha("123456");
        
        this.usuarioRepository.save(usuario);
        Usuario login = usuarioRepository.buscarLogin("Gustavo", "123456"); 
        Assert.assertNotNull(login); 
        Assert.assertEquals("Gustavo", login.getUser()); 
    }
}
