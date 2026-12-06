package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void listarAlunosAtivos() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Lucas Ativo Controller");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("800001");
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", hasItem(
                        hasProperty("nome", is("Lucas Ativo Controller"))
                )));
    }

    @Test
    public void inserirAlunoComSucesso() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Camila Ferreira")
                        .param("turno", "NOTURNO")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("matricula", "800002"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }

    @Test
    public void listarTodosAlunos() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Rafael Lima");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("800003");
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andExpect(model().attribute("alunosList", hasItem(
                        hasProperty("nome", is("Rafael Lima"))
                )));
    }

    @Test
    public void pesquisarAlunoPorNome() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Mariana Costa");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("800004");
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "Mariana"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasItem(
                        hasProperty("nome", is("Mariana Costa"))
                )));
    }
}