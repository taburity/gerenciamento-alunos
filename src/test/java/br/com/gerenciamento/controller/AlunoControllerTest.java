package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    @BeforeEach
    void limparBase() {
        alunoRepository.deleteAll();
    }

    @Test
    void insertAlunosDeveRetornarFormularioComAluno() throws Exception {
        mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeExists("aluno"));
    }

    @Test
    void inserirAlunoDeveSalvarQuandoFormularioForValido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Carlos Silva")
                        .param("matricula", "MAT001")
                        .param("curso", Curso.ADMINISTRACAO.name())
                        .param("status", Status.ATIVO.name())
                        .param("turno", Turno.NOTURNO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        assertEquals(1, alunoRepository.count());
        assertEquals("Carlos Silva", alunoRepository.findAll().get(0).getNome());
    }

    @Test
    void inserirAlunoNaoDeveSalvarQuandoFormularioForInvalido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "")
                        .param("matricula", "MAT001")
                        .param("curso", Curso.ADMINISTRACAO.name())
                        .param("status", Status.ATIVO.name())
                        .param("turno", Turno.NOTURNO.name()))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"));

        assertEquals(0, alunoRepository.count());
    }

    @Test
    void removerAlunoDeveExcluirRegistroERedirecionar() throws Exception {
        Aluno aluno = criarAluno("Fernanda Souza", "MAT002");
        Aluno alunoSalvo = alunoRepository.save(aluno);

        mockMvc.perform(get("/remover/{id}", alunoSalvo.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        assertFalse(alunoRepository.findById(alunoSalvo.getId()).isPresent());
    }

    private Aluno criarAluno(String nome, String matricula) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        return aluno;
    }
}
