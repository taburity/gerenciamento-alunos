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
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceAluno serviceAluno;

    @Test
    public void pesquisarAlunoComNomeVazioRetornaTodos() throws Exception {

        List<Aluno> alunos = List.of(
                criarAluno("Carlos Silva", "111111", Status.ATIVO),
                criarAluno("Maria Souza", "222222", Status.INATIVO)
        );

        when(serviceAluno.findAll()).thenReturn(alunos);

        mockMvc.perform(
                post("/pesquisar-aluno")
                        .param("nome", "")
        )
        .andExpect(status().isOk())
        .andExpect(model().attribute("ListaDeAlunos", alunos));

        verify(serviceAluno).findAll();

        verify(serviceAluno, never())
                .findByNomeContainingIgnoreCase(any());
    }


    @Test
    public void pesquisarAlunoComNomePreenchido() throws Exception {

        List<Aluno> alunos = List.of(
                criarAluno("Vinicius Silva", "333333", Status.ATIVO)
        );

        when(serviceAluno.findByNomeContainingIgnoreCase("Vinicius"))
                .thenReturn(alunos);

        mockMvc.perform(
                post("/pesquisar-aluno")
                        .param("nome", "Vinicius")
        )
        .andExpect(status().isOk())
        .andExpect(model().attribute("ListaDeAlunos", alunos));

        verify(serviceAluno)
                .findByNomeContainingIgnoreCase("Vinicius");

        verify(serviceAluno, never()).findAll();
    }

    @Test
    public void inserirAlunoValido() throws Exception {

        doNothing()
                .when(serviceAluno)
                .save(any(Aluno.class));

        mockMvc.perform(
                post("/InsertAlunos")
                        .param("nome", "Pedro Henrique")
                        .param("matricula", "444444")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO")
        )
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/alunos-adicionados"));

        verify(serviceAluno).save(any(Aluno.class));
    }

    @Test
    public void removerAlunoPorId() throws Exception {

        doNothing()
                .when(serviceAluno)
                .deleteById(10L);

        mockMvc.perform(
                get("/remover/{id}", 10L)
        )
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/alunos-adicionados"));

        verify(serviceAluno).deleteById(10L);
    }


    private Aluno criarAluno(
            String nome,
            String matricula,
            Status status) {

        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setTurno(Turno.NOTURNO);

        return aluno;
    }
}