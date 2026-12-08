
package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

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
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    // Teste 1: verifica a página de alunos ativos e sua lista
    @Test
    public void listarAlunosAtivos() throws Exception {
        alunoRepository.save(
                criarAluno("Aluno Ativo", "ATV101", Status.ATIVO));

        alunoRepository.save(
                criarAluno("Aluno Inativo", "INA101", Status.INATIVO));

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos",
                        org.hamcrest.Matchers.hasSize(1)));
    }

    // Teste 2: verifica a abertura do formulário de cadastro
    @Test
    public void abrirFormularioDeCadastro() throws Exception {
        mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeExists("aluno"));
    }

    // Teste 3: verifica o cadastro de um aluno válido
    @Test
    public void cadastrarAlunoValido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Maria Eduarda")
                        .param("matricula", "MAT102")
                        .param("curso", "ADMINISTRACAO")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertTrue(
                alunoRepository.findByNomeContainingIgnoreCase("Maria Eduarda")
                        .size() > 0);
    }

    // Teste 4: verifica a página que lista os alunos cadastrados
    @Test
    public void listarAlunosCadastrados() throws Exception {
        alunoRepository.save(
                criarAluno("Carlos Eduardo", "MAT103", Status.ATIVO));

        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andExpect(model().attribute("alunosList",
                        org.hamcrest.Matchers.hasSize(1)));
    }
}

