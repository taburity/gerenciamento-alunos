package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        this.alunoRepository.deleteAll();
    }

    @Test
    public void listarAlunosAtivos() throws Exception {
        Aluno ativo = new Aluno();
        ativo.setNome("Amanda Oliveira");
        ativo.setMatricula("2026100");
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setStatus(Status.ATIVO);
        ativo.setTurno(Turno.MATUTINO);
        this.serviceAluno.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Bruno Santos");
        inativo.setMatricula("2026101");
        inativo.setCurso(Curso.DIREITO);
        inativo.setStatus(Status.INATIVO);
        inativo.setTurno(Turno.NOTURNO);
        this.serviceAluno.save(inativo);

        this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", hasSize(1)))
                .andExpect(model().attribute("alunosAtivos", hasItem(
                        hasProperty("nome", is("Amanda Oliveira"))
                )));
    }

    @Test
    public void inserirAlunoValido() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Camila Ferreira")
                        .param("matricula", "2026102")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }

    @Test
    public void listarTodosAlunosAdicionados() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Diego Martins");
        aluno.setMatricula("2026103");
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andExpect(model().attribute("alunosList", hasSize(1)));
    }

    @Test
    public void pesquisarAlunoPorNome() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Helena Ribeiro");
        aluno.setMatricula("2026104");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        this.serviceAluno.save(aluno);

        this.mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "Helena"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(1)));
    }
}