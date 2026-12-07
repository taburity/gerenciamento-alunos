package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;
import java.util.NoSuchElementException;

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
    private ServiceAluno serviceAluno;

    private Aluno criarAlunoPadrao() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        return aluno;
    }

    @Test
    public void listarAlunosAtivos() throws Exception {
        Aluno ativo = criarAlunoPadrao();
        ativo.setMatricula("101010");
        ativo.setStatus(Status.ATIVO);
        Aluno inativo = criarAlunoPadrao();
        inativo.setMatricula("202020");
        inativo.setStatus(Status.INATIVO);
        this.serviceAluno.save(ativo);
        this.serviceAluno.save(inativo);

        MvcResult result = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();
        List<Aluno> listaRetornada = (List<Aluno>) result.getModelAndView().getModel().get("alunosAtivos");

        boolean achouAtivo = false;
        boolean achouInativo = false;
        for (Aluno a : listaRetornada) {
            Assert.assertEquals(Status.ATIVO, a.getStatus());
            if (a.getId().equals(ativo.getId())) {
                achouAtivo = true;
            }
            if (a.getId().equals(inativo.getId())) {
                achouInativo = true;
            }
        }
        Assert.assertTrue(achouAtivo);
        Assert.assertFalse(achouInativo);
    }

    @Test
    public void inserirAluno() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Lucas Pereira")
                        .param("matricula", "777888")
                        .param("curso", "ADMINISTRACAO")
                        .param("status", "ATIVO")
                        .param("turno", "NOTURNO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("Lucas Pereira");
        Assert.assertFalse(encontrados.isEmpty());
    }

    @Test
    public void carregarTelaEdicao() throws Exception {
        Aluno aluno = criarAlunoPadrao();
        aluno.setNome("Fernanda Costa");
        this.serviceAluno.save(aluno);

        MvcResult result = this.mockMvc.perform(get("/editar/" + aluno.getId()))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/editar"))
                .andExpect(model().attributeExists("aluno"))
                .andReturn();
        Aluno alunoNoModel = (Aluno) result.getModelAndView().getModel().get("aluno");
        Assert.assertEquals(aluno.getId(), alunoNoModel.getId());
        Assert.assertEquals("Fernanda Costa", alunoNoModel.getNome());
    }

    @Test
    public void removerAluno() throws Exception {
        Aluno aluno = criarAlunoPadrao();
        this.serviceAluno.save(aluno);
        Long idSalvo = aluno.getId();

        this.mockMvc.perform(get("/remover/" + idSalvo))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(idSalvo);
        });
    }
}