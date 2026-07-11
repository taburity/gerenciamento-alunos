package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    void deveRetornarListaCompletaQuandoNomeVazioEmPesquisarAluno() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno").param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(view().name("Aluno/pesquisa-resultado"));
    }

    @Test
    void deveListarAlunos() throws Exception {
        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosList"))
                .andExpect(view().name("Aluno/listAlunos"));
    }

    @Test
    void deveSalvarAlunoValido() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Aluno Teste")
                        .param("matricula", "123")
                        .param("curso", Curso.ADMINISTRACAO.name())
                        .param("status", Status.ATIVO.name())
                        .param("turno", Turno.DIURNO.name())
                )
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }

    @Test
    void deveRemoverAlunoExistente() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Teste");
        aluno.setMatricula("123");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.DIURNO);
        Aluno salvo = alunoRepository.save(aluno);

        mockMvc.perform(get("/remover/{id}", salvo.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }
}
