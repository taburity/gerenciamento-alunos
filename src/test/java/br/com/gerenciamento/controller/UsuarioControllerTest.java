package br.com.gerenciamento.controller;

import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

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
        usuario.setNome("Admin");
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
        usuario.setNome("Buscar");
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
        usuario.setNome("Login");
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
