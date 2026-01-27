package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ServiceAluno serviceAluno;

    private Aluno alunoAtivo;
    private Aluno alunoInativo;

    @Before
    public void setup() {
        // Aluno ativo
        alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Silva");
        alunoAtivo.setMatricula("123");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);
        serviceAluno.save(alunoAtivo);

        // Aluno inativo
        alunoInativo = new Aluno();
        alunoInativo.setNome("Ana Souza");
        alunoInativo.setMatricula("456");
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);
        serviceAluno.save(alunoInativo);
    }

    @Test
    public void testListaAlunosAtivos() throws Exception {
        mockMvc.perform(get("/alunos-ativos"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosAtivos"))
                .andExpect(model().attribute("alunosAtivos", hasItem(
                        hasProperty("nome", is("Lucas Silva"))
                )))
                .andExpect(model().attribute("alunosAtivos", not(hasItem(
                        hasProperty("nome", is("Ana Souza"))
                ))));
    }

    @Test
    public void testListaAlunosInativos() throws Exception {
        mockMvc.perform(get("/alunos-inativos"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("alunosInativos"))
                .andExpect(model().attribute("alunosInativos", hasItem(
                        hasProperty("nome", is("Ana Souza"))
                )))
                .andExpect(model().attribute("alunosInativos", not(hasItem(
                        hasProperty("nome", is("Lucas Silva"))
                ))));
    }

    @Test
    public void testPesquisarAlunoPorNome() throws Exception {
        mockMvc.perform(post("/pesquisar-aluno").param("nome", "lucas"))
                .andExpect(status().isOk())
                .andExpect(model().attributeExists("ListaDeAlunos"))
                .andExpect(model().attribute("ListaDeAlunos", hasItem(
                        hasProperty("nome", is("Lucas Silva"))
                )))
                .andExpect(model().attribute("ListaDeAlunos", not(hasItem(
                        hasProperty("nome", is("Ana Souza"))
                ))));
    }

    @Test
    public void testRemoverAluno() throws Exception {
        mockMvc.perform(get("/remover/" + alunoAtivo.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/alunos-adicionados"));
    }
}
