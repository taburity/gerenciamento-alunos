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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest(properties = "spring.datasource.url=jdbc:hsqldb:mem:alunoControllerTest")
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    @SuppressWarnings("unchecked")
    public void alunosAtivosRetornaViewEListaDeAlunosAtivos() throws Exception {
        Aluno ativo = criarAluno("Carla Ativa", "4001", Status.ATIVO);
        Aluno inativo = criarAluno("Diego Inativo", "4002", Status.INATIVO);
        this.serviceAluno.save(ativo);
        this.serviceAluno.save(inativo);

        MvcResult resultado = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        List<Aluno> alunosAtivos =
                (List<Aluno>) resultado.getModelAndView().getModel().get("alunosAtivos");

        Assert.assertTrue(alunosAtivos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertTrue(alunosAtivos.stream().noneMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertTrue(alunosAtivos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void inserirAlunoValidoSalvaERedirecionaParaListagem() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Helena Duarte")
                        .param("matricula", "4003")
                        .param("curso", "INFORMATICA")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> encontrados = this.serviceAluno.findByNomeContainingIgnoreCase("Helena Duarte");

        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("4003", encontrados.get(0).getMatricula());
        Assert.assertEquals(Curso.INFORMATICA, encontrados.get(0).getCurso());
    }

    @Test
    public void inserirAlunoComNomeInvalidoVoltaParaFormularioSemSalvar() throws Exception {
        int quantidadeAntes = this.serviceAluno.findAll().size();

        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Zé")
                        .param("matricula", "4004")
                        .param("curso", "DIREITO")
                        .param("turno", "MATUTINO")
                        .param("status", "ATIVO"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeHasFieldErrors("aluno", "nome"));

        Assert.assertEquals(quantidadeAntes, this.serviceAluno.findAll().size());
    }

    @Test
    public void removerAlunoExcluiERedirecionaParaListagem() throws Exception {
        Aluno aluno = criarAluno("Igor Removido", "4005", Status.ATIVO);
        this.serviceAluno.save(aluno);
        Long id = aluno.getId();

        this.mockMvc.perform(get("/remover/{id}", id))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        Assert.assertThrows(NoSuchElementException.class, () -> this.serviceAluno.getById(id));
    }
}
