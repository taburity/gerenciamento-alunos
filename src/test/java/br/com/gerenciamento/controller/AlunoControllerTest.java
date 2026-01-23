package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void deveRetornarIndexHome() throws Exception {
        mockMvc.perform(get("/index"))
                .andExpect(status().isOk())
                .andExpect(view().name("home/index"));
    }

    @Test
    public void deveRetornarListaDeAlunos() throws Exception {
        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"));
    }

    @Test
    public void deveSalvarAlunoComSucesso() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Apolo")
                .param("curso", "INFORMATICA")
                .param("matricula", "123456")
                .param("turno", "MATUTINO")
                .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/alunos-adicionados"));
    }

    @Test
    public void deveAbrirFormularioEdicao() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste");
        aluno.setMatricula("654321");
        aluno.setStatus(Status.ATIVO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        serviceAluno.save(aluno);

        mockMvc.perform(get("/editar/" + aluno.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/editar"));
    }
}