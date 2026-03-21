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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class UsuarioControllerTest {

  @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
  
    @Test
    public void cadastrarUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Admin");
        usuario.setEmail("admin@controller.com");
        usuario.setSenha("123456");

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isOk());
    }

    @Test
    public void listarUsuarios() throws Exception {
        mockMvc.perform(get("/usuarios"))
                .andExpect(status().isOk());
    }

    @Test
    public void buscarUsuarioPorId() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Buscar");
        usuario.setEmail("buscar@controller.com");
        usuario.setSenha("123456");

        String response = mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuario)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Usuario salvo = objectMapper.readValue(response, Usuario.class);

        mockMvc.perform(get("/usuarios/" + salvo.getId()))
                .andExpect(status().isOk());
    }

    @Test
    public void loginUsuario() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setUser("Login");
        usuario.setEmail("login@controller.com");
        usuario.setSenha("123456");

        mockMvc.perform(post("/usuarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(usuario)))
                .andExpect(status().isOk());

        mockMvc.perform(post("/usuarios/login")
                .param("email", "login@controller.com")
                .param("senha", "123456"))
                .andExpect(status().isOk());
    }
}
