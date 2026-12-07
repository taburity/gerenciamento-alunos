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
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@AutoConfigureTestDatabase 
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno salvarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("20260001");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return alunoRepository.save(aluno);
    }

    @SuppressWarnings("unchecked")
    private List<Aluno> listaDoModelo(MvcResult result, String atributo) {
        return (List<Aluno>) result.getModelAndView().getModel().get(atributo);
    }

    @Test
    void getAlunosAtivos_retornaViewEListaDeAlunosAtivos() throws Exception {
        Aluno ativo = salvarAluno("Ana Ativa", Status.ATIVO);
        Aluno inativo = salvarAluno("Bia Inativa", Status.INATIVO);

        MvcResult result = mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        List<Aluno> lista = listaDoModelo(result, "alunosAtivos");
        assertTrue(lista.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        assertTrue(lista.stream().noneMatch(a -> a.getId().equals(inativo.getId())));
        assertTrue(lista.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    void getAlunosAdicionados_retornaViewListagemComAlunos() throws Exception {
        Aluno aluno = salvarAluno("Carlos Listado", Status.ATIVO);

        MvcResult result = mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"))
                .andReturn();

        assertTrue(listaDoModelo(result, "alunosList").stream()
                .anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    void postInsertAlunos_alunoValido_salvaERedirecionaParaListagem() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Daniela Cadastrada")
                        .param("matricula", "20260002")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        assertFalse(alunoRepository.findByNomeContainingIgnoreCase("Daniela Cadastrada").isEmpty());
    }

    @Test
    void postInsertAlunos_semNome_voltaParaFormularioENaoSalva() throws Exception {
        long totalAntes = alunoRepository.count();

        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "")
                        .param("matricula", "20260003")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"));

        assertEquals(totalAntes, alunoRepository.count());
    }

    @Test
    void getRemover_removeAlunoERedirecionaParaListagem() throws Exception {
        Aluno aluno = salvarAluno("Eduardo Removido", Status.ATIVO);

        mockMvc.perform(get("/remover/{id}", aluno.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        assertFalse(alunoRepository.existsById(aluno.getId()));
    }
}
