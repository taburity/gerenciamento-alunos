package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void pesquisarAlunoWithEmptyNomeReturnsAllAlunos() throws Exception {
        alunoRepository.save(criarAluno("Aluno Um", Status.ATIVO));
        alunoRepository.save(criarAluno("Aluno Dois", Status.INATIVO));

        mockMvc.perform(post("/pesquisar-aluno").param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(2)));
    }

    @Test
    public void pesquisarAlunoWithSearchTermReturnsMatchingAlunos() throws Exception {
        alunoRepository.save(criarAluno("Maria Silva", Status.ATIVO));
        alunoRepository.save(criarAluno("Joao Pedro", Status.ATIVO));

        mockMvc.perform(post("/pesquisar-aluno").param("nome", "maria"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(1)));
    }

    @Test
    public void alunosAtivosEndpointReturnsAtivos() throws Exception {
        alunoRepository.save(criarAluno("Aluno Ativo", Status.ATIVO));
        alunoRepository.save(criarAluno("Aluno Inativo", Status.INATIVO));

        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-ativos"))
                .andExpect(model().attributeExists("alunosAtivos"));
    }

    @Test
    public void alunosInativosEndpointReturnsInativos() throws Exception {
        alunoRepository.save(criarAluno("Aluno Ativo", Status.ATIVO));
        alunoRepository.save(criarAluno("Aluno Inativo", Status.INATIVO));

        mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/alunos-inativos"))
                .andExpect(model().attributeExists("alunosInativos"));
    }
}

