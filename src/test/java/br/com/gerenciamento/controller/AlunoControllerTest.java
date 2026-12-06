package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @MockBean
    private ServiceAluno serviceAluno;

    private MockMvc mockMvc;

    @Before
    public void configurarMockMvc() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    private Aluno novoAluno(Long id, String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setId(id);
        aluno.setNome(nome);
        aluno.setMatricula("ACA2026001");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(status);
        aluno.setTurno(Turno.MATUTINO);
        return aluno;
    }

    @Test
    public void listaAlunosAtivosRetornaAViewEOsAlunosAtivos() throws Exception {
        List<Aluno> alunosAtivos = List.of(
                novoAluno(1L, "Carlos Ativo", Status.ATIVO),
                novoAluno(2L, "Maria Ativa", Status.ATIVO));
        Mockito.when(serviceAluno.findByStatusAtivo()).thenReturn(alunosAtivos);

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attribute("alunosAtivos", alunosAtivos));

        Mockito.verify(serviceAluno).findByStatusAtivo();
    }

    @Test
    public void inserirAlunoValidoSalvaPeloServicoERedirecionaParaAListagem() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Maria Souza")
                        .param("matricula", "ACA2026123")
                        .param("curso", "INFORMATICA")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        ArgumentCaptor<Aluno> captor = ArgumentCaptor.forClass(Aluno.class);
        Mockito.verify(serviceAluno).save(captor.capture());
        Aluno salvo = captor.getValue();
        Assert.assertEquals("Maria Souza", salvo.getNome());
        Assert.assertEquals("ACA2026123", salvo.getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, salvo.getCurso());
        Assert.assertEquals(Status.ATIVO, salvo.getStatus());
        Assert.assertEquals(Turno.NOTURNO, salvo.getTurno());
    }

    @Test
    public void inserirAlunoComNomeInvalidoNaoSalvaERetornaAoFormulario() throws Exception {
        mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Ana")
                        .param("matricula", "ACA2026123")
                        .param("curso", "INFORMATICA")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeHasFieldErrors("aluno", "nome"));

        Mockito.verify(serviceAluno, Mockito.never()).save(Mockito.any(Aluno.class));
    }

    @Test
    public void removerAlunoExcluiPeloServicoERedirecionaParaAListagem() throws Exception {
        mockMvc.perform(get("/remover/7"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Mockito.verify(serviceAluno).deleteById(7L);
    }
}
