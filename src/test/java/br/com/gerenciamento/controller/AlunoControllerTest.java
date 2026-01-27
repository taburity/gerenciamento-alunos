package br.com.gerenciamento.controller;

import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

  @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void cadastrarAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("João");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("C001");

        mockMvc.perform(post("/alunos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(aluno)))
                .andExpect(status().isOk());
    }

    @Test
    public void listarAlunos() throws Exception {
        mockMvc.perform(get("/alunos"))
                .andExpect(status().isOk());
    }

    @Test
    public void buscarAlunoPorId() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("C002");

        String response = mockMvc.perform(post("/alunos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(aluno)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Aluno salvo = objectMapper.readValue(response, Aluno.class);

        mockMvc.perform(get("/alunos/" + salvo.getId()))
                .andExpect(status().isOk());
    }

    @Test
    public void listarAlunosAtivos() throws Exception {
        mockMvc.perform(get("/alunos/ativos"))
                .andExpect(status().isOk());
    }
}
