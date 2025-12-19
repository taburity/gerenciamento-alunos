package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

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
    private AlunoRepository alunoRepository;

    // --- TESTE 1: Inserir Aluno (POST) ---
    @Test
    public void insertAlunos() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Aluno Teste Controller")
                .param("matricula", "123456")
                .param("curso", "ADMINISTRACAO")
                .param("turno", "NOTURNO")
                .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection()) // Espera redirecionamento
                .andExpect(view().name("redirect:/alunos-adicionados"));
    }

    // --- TESTE 2: Listar Alunos (GET) ---
    @Test
    public void listagemAlunos() throws Exception {
        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"));
    }

    // --- TESTE 3: Editar Aluno (GET do formulário) ---
    @Test
    public void editarAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Edit");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("111222");
        alunoRepository.save(aluno);

        mockMvc.perform(get("/editar/" + aluno.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/editar"))
                .andExpect(model().attributeExists("aluno"));
    }

    // --- TESTE 4: Remover Aluno (GET) ---
    @Test
    public void removerAluno() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Remover");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999888");
        alunoRepository.save(aluno);

        mockMvc.perform(get("/remover/" + aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(view().name("redirect:/alunos-adicionados"));
    }
}