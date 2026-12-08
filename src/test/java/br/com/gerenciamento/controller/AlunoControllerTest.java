package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.enums.*;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoControllerTest {

    @Autowired
    private AlunoController controller;

    @Autowired
    private ServiceAluno serviceAluno;

    private MockMvc mvc;

    @Before
    public void configurar() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    public void listarAlunosAtivos() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Juliana");
        aluno.setMatricula("700001");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(Status.ATIVO);
        serviceAluno.save(aluno);

        mvc.perform(get("/alunos-ativos"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/alunos-ativos"))
            .andExpect(model().attribute("alunosAtivos",
                hasItem(hasProperty("id", is(aluno.getId())))));
    }

    @Test
    public void abrirFormularioAluno() throws Exception {
        mvc.perform(get("/inserirAlunos"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/formAluno"))
            .andExpect(model().attributeExists("aluno"));
    }

    @Test
    public void listarTodosAlunos() throws Exception {
        mvc.perform(get("/alunos-adicionados"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/listAlunos"))
            .andExpect(model().attributeExists("alunosList"));
    }

    @Test
    public void inserirAlunoValido() throws Exception {
        mvc.perform(post("/InsertAlunos")
            .param("nome", "Roberto")
            .param("matricula", "700002")
            .param("curso", "ADMINISTRACAO")
            .param("turno", "NOTURNO")
            .param("status", "ATIVO"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertFalse(serviceAluno.findByNomeContainingIgnoreCase("Roberto").isEmpty());
    }
}
