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

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // O service e substituido por um mock: o teste foca no controller
    // (rota, view, atributos do model e redirecionamento).
    @MockBean
    private ServiceAluno serviceAluno;

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    // OBRIGATORIO: GET /alunos-ativos -> view esperada + lista de alunos ativos
    @Test
    public void alunosAtivosRetornaViewELista() throws Exception {
        // Arrange
        List<Aluno> ativos = Arrays.asList(
                criarAluno("Ana Ativa", Status.ATIVO),
                criarAluno("Carlos Ativo", Status.ATIVO));
        when(serviceAluno.findByStatusAtivo()).thenReturn(ativos);

        // Act + Assert
        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", ativos));
    }

    @Test
    public void alunosInativosRetornaViewELista() throws Exception {
        // Arrange
        List<Aluno> inativos = Arrays.asList(criarAluno("Bruno Inativo", Status.INATIVO));
        when(serviceAluno.findByStatusInativo()).thenReturn(inativos);

        // Act + Assert
        mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andExpect(model().attribute("alunosInativos", inativos));
    }

    @Test
    public void inserirAlunosRetornaFormularioComAlunoVazio() throws Exception {
        mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeExists("aluno"));
    }

    @Test
    public void insertAlunosValidoChamaServiceERedirecionaParaListagem() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Maria Souza")
                        .param("matricula", "123456")
                        .param("curso", "ADMINISTRACAO")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        verify(serviceAluno, times(1)).save(any(Aluno.class));
    }
}