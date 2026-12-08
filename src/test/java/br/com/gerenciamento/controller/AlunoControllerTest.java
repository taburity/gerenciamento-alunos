package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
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

    @Before
    public void limparBanco() {
        alunoRepository.deleteAll();
    }

    private Aluno salvarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return alunoRepository.save(aluno);
    }

    // alunos ativos
    @Test
    @SuppressWarnings("unchecked")
    public void alunosAtivosRetornaViewEListaDeAtivos() throws Exception {
        salvarAluno("Ana Ativa", "300001", Status.ATIVO);
        salvarAluno("Carlos Inativo", "300002", Status.INATIVO);

        var resultado = mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        List<Aluno> lista = (List<Aluno>) resultado.getModelAndView().getModel().get("alunosAtivos");
        assertEquals(1, lista.size());
        assertEquals("Ana Ativa", lista.get(0).getNome());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void alunosInativosRetornaViewEListaDeInativos() throws Exception {
        salvarAluno("Ana Ativa", "300001", Status.ATIVO);
        salvarAluno("Carlos Inativo", "300002", Status.INATIVO);

        var resultado = mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andExpect(model().attributeExists("alunosInativos"))
                .andReturn();

        List<Aluno> lista = (List<Aluno>) resultado.getModelAndView().getModel().get("alunosInativos");
        assertEquals(1, lista.size());
        assertEquals("Carlos Inativo", lista.get(0).getNome());
    }

    @Test
    public void listagemAlunosRetornaViewComLista() throws Exception {
        salvarAluno("Maira Silva", "300003", Status.ATIVO);

        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"));
    }

    @Test
    public void formularioDeInsercaoRetornaViewComAlunoVazio() throws Exception {
        mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeExists("aluno"));
    }

    @Test
    public void inserirAlunoValidoSalvaERedireciona() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Laura Maria")
                        .param("matricula", "300004")
                        .param("curso", "ADMINISTRACAO")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> alunos = alunoRepository.findAll();
        assertEquals(1, alunos.size());
        assertTrue(alunos.get(0).getNome().equals("Laura Maria"));
    }
}
