package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(AlunoController.class)
class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceAluno serviceAluno;

    @Test
    void deveRetornarTodosAlunosQuandoPesquisarComNomeVazio() throws Exception {
        List<Aluno> alunos = List.of(criarAluno("Maria Silva", Status.ATIVO),
                criarAluno("Joao Santos", Status.INATIVO));
        when(serviceAluno.findAll()).thenReturn(alunos);

        mockMvc.perform(post("/pesquisar-aluno").param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(2)));

        verify(serviceAluno, times(1)).findAll();
        verify(serviceAluno, never()).findByNomeContainingIgnoreCase(any());
    }

    @Test
    void devePesquisarAlunoQuandoNomeExistir() throws Exception {
        List<Aluno> alunos = List.of(criarAluno("Maria Silva", Status.ATIVO));
        when(serviceAluno.findByNomeContainingIgnoreCase("Maria")).thenReturn(alunos);

        mockMvc.perform(post("/pesquisar-aluno").param("nome", "Maria"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(1)));

        verify(serviceAluno, times(1)).findByNomeContainingIgnoreCase("Maria");
        verify(serviceAluno, never()).findAll();
    }

    @Test
    void deveRetornarListaVaziaQuandoPesquisaNaoEncontrarAluno() throws Exception {
        when(serviceAluno.findByNomeContainingIgnoreCase("Inexistente")).thenReturn(List.of());

        mockMvc.perform(post("/pesquisar-aluno").param("nome", "Inexistente"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(0)));

        verify(serviceAluno, times(1)).findByNomeContainingIgnoreCase("Inexistente");
    }

    @Test
    void deveRedirecionarAoInserirAlunoValido() throws Exception {

        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Aluno Valido")
                .param("matricula", "123456")
                .param("curso", Curso.ADMINISTRACAO.name())
                .param("status", Status.ATIVO.name())
                .param("turno", Turno.NOTURNO.name()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        verify(serviceAluno, times(1)).save(any(Aluno.class));
    }

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setTurno(Turno.NOTURNO);
        return aluno;
    }
}
