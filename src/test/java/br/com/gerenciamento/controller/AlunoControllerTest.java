package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import jakarta.transaction.Transactional;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository repository;

    private Aluno aluno;

    @Before
    public void setup() {
        aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
    }

    @Test
    public void getAlunosAtivos() throws Exception {
        repository.save(aluno);

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attribute("alunosAtivos", hasSize(1)));
    }

    @Test
    public void postInsertAluno() throws Exception {
        Assert.assertTrue(
                repository
                        .findByNomeContainingIgnoreCase(aluno.getNome())
                        .isEmpty()
        );

        mockMvc.perform(post("/InsertAlunos")
                    .param("nome", aluno.getNome())
                    .param("turno", aluno.getTurno().toString())
                    .param("curso", aluno.getCurso().toString())
                    .param("status", aluno.getStatus().toString())
                    .param("matricula", aluno.getMatricula())
                )
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertFalse(repository
                .findByNomeContainingIgnoreCase(aluno.getNome())
                .isEmpty()
        );
    }

    @Test
    public void dontShouldPostInsertAluno() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "")
                        .param("turno", "NOTURNO")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("matricula", "123456")
                )
                .andExpect(status().isOk())
                .andExpect(model().attributeHasFieldErrors("aluno", "nome"));
    }


    @Test
    public void getAlunosAdicionados() throws Exception {
        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosList"));
    }

}
