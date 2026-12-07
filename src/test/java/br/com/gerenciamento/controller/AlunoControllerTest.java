package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

// AFTER_CLASS descarta o banco em memoria ao final: como este teste apaga
// registros, isso evita afetar o AlunoServiceTest.getById (que assume id 1).
@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private AlunoRepository alunoRepository;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
        this.alunoRepository.deleteAll();
    }

    private Aluno salvarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return this.alunoRepository.save(aluno);
    }

    @Test
    @SuppressWarnings("unchecked")
    public void alunosAtivosRetornaViewEListaDeAlunosAtivos() throws Exception {
        Aluno ativo = salvarAluno("Aluno Ativo", Status.ATIVO);
        salvarAluno("Aluno Inativo", Status.INATIVO);

        MvcResult result = this.mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"))
                .andReturn();

        List<Aluno> alunosAtivos =
                (List<Aluno>) result.getModelAndView().getModel().get("alunosAtivos");
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals(ativo.getId(), alunosAtivos.get(0).getId());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void alunosInativosRetornaViewEListaDeAlunosInativos() throws Exception {
        salvarAluno("Aluno Ativo", Status.ATIVO);
        Aluno inativo = salvarAluno("Aluno Inativo", Status.INATIVO);

        MvcResult result = this.mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andExpect(model().attributeExists("alunosInativos"))
                .andReturn();

        List<Aluno> alunosInativos =
                (List<Aluno>) result.getModelAndView().getModel().get("alunosInativos");
        Assert.assertEquals(1, alunosInativos.size());
        Assert.assertEquals(inativo.getId(), alunosInativos.get(0).getId());
    }

    @Test
    public void inserirAlunoValidoPersisteERedirecionaParaListagem() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "Aluno Novo")
                        .param("matricula", "123456")
                        .param("curso", "INFORMATICA")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));

        List<Aluno> salvos = this.alunoRepository.findByNomeContainingIgnoreCase("Aluno Novo");
        Assert.assertEquals(1, salvos.size());
        Assert.assertEquals(Status.ATIVO, salvos.get(0).getStatus());
    }

    @Test
    public void inserirAlunoInvalidoRetornaFormularioENaoPersiste() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                        .param("nome", "")
                        .param("matricula", "123456")
                        .param("curso", "INFORMATICA")
                        .param("turno", "NOTURNO")
                        .param("status", "ATIVO"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeHasFieldErrors("aluno", "nome"));

        Assert.assertEquals(0, this.alunoRepository.count());
    }
}
