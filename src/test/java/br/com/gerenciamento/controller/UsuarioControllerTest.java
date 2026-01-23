package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Usuario;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void deveSalvarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("joao123");
        usuario.setEmail("joao123@email.com");
        usuario.setSenha("123456");

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isOk());
    }

    @Test
    public void naoDeveSalvarUsuarioComEmailDuplicado() throws Exception {
        Usuario usuario1 = new Usuario();
        usuario1.setUser("maria");
        usuario1.setEmail("maria@email.com");
        usuario1.setSenha("123");

        Usuario usuario2 = new Usuario();
        usuario2.setUser("maria2");
        usuario2.setEmail("maria@email.com"); // mesmo email
        usuario2.setSenha("456");

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario1)))
                .andExpect(status().isOk());

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario2)))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void deveLogarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("loginuser");
        usuario.setEmail("login@email.com");
        usuario.setSenha("123456");

        mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isOk());

        mockMvc.perform(post("/usuarios/login")
                        .param("user", "loginuser")
                        .param("senha", "123456"))
                .andExpect(status().isOk());
    }

    @Test
    public void naoDeveLogarUsuarioInvalido() throws Exception {
        mockMvc.perform(post("/usuarios/login")
                        .param("user", "inexistente")
                        .param("senha", "errada"))
                .andExpect(status().isBadRequest());
    }
    
}
