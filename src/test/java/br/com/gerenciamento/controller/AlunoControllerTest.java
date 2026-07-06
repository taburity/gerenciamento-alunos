package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome) {
        Aluno a = new Aluno();
        a.setNome(nome);
        a.setTurno(Turno.NOTURNO);
        a.setCurso(Curso.ADMINISTRACAO);
        a.setStatus(Status.ATIVO);
        a.setMatricula(nome + "123");
        return alunoRepository.save(a);
    }

    @Test
    public void pesquisarAlunoNomeVazio_retornaTodos() throws Exception {
        criarAluno("Ana Paula");
        criarAluno("Bruno");

        mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasSize(2)));
    }

    @Test
    public void pesquisarAlunoComNome_filtraResultados() throws Exception {
        criarAluno("Carlos");
        criarAluno("Ana Paula");

        mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "car"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("ListaDeAlunos", hasSize(1)));
    }

    @Test
    public void pesquisarAlunoSemParametro_retornaTodos() throws Exception {
        criarAluno("Joaozinho");

        mockMvc.perform(post("/pesquisar-aluno"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"));
    }

    @Test
    public void pesquisarAlunoNomeInexistente_retornaListaVazia() throws Exception {
        criarAluno("Pedro Henrique");

        mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "xyz"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("ListaDeAlunos", hasSize(0)));
    }


}
