package br.com.gerenciamento.controller;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.nullValue;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;

@RunWith(SpringRunner.class)
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(
            String nome, String matricula, Status status) {

        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);

        return aluno;
    }

    @Test
    public void listarAlunosAtivos() throws Exception {

        Aluno ativo = alunoRepository.save(
            criarAluno("Mariana Silva", "300001", Status.ATIVO)
        );

        Aluno inativo = alunoRepository.save(
            criarAluno("Carlos Souza", "300002", Status.INATIVO)
        );

        mockMvc.perform(get("/alunos-ativos"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/alunos-ativos"))
            .andExpect(model().attributeExists("alunosAtivos"))
            .andExpect(model().attribute(
                "alunosAtivos",
                hasItem(hasProperty("id", is(ativo.getId())))
            ))
            .andExpect(model().attribute(
                "alunosAtivos",
                not(hasItem(
                    hasProperty("id", is(inativo.getId()))
                ))
            ))
            .andExpect(model().attribute(
                "alunosAtivos",
                everyItem(
                    hasProperty("status", is(Status.ATIVO))
                )
            ));
    }

    @Test
    public void listarAlunosInativos() throws Exception {

        Aluno ativo = alunoRepository.save(
            criarAluno("Fernanda Lima", "300003", Status.ATIVO)
        );

        Aluno inativo = alunoRepository.save(
            criarAluno("Roberto Alves", "300004", Status.INATIVO)
        );

        mockMvc.perform(get("/alunos-inativos"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/alunos-inativos"))
            .andExpect(model().attributeExists("alunosInativos"))
            .andExpect(model().attribute(
                "alunosInativos",
                hasItem(hasProperty("id", is(inativo.getId())))
            ))
            .andExpect(model().attribute(
                "alunosInativos",
                not(hasItem(
                    hasProperty("id", is(ativo.getId()))
                ))
            ))
            .andExpect(model().attribute(
                "alunosInativos",
                everyItem(
                    hasProperty("status", is(Status.INATIVO))
                )
            ));
    }

    @Test
    public void exibirFormularioDeCadastro() throws Exception {

        mockMvc.perform(get("/inserirAlunos"))
            .andExpect(status().isOk())
            .andExpect(view().name("Aluno/formAluno"))
            .andExpect(model().attributeExists("aluno"))
            .andExpect(model().attribute(
                "aluno", instanceOf(Aluno.class)
            ))
            .andExpect(model().attribute(
                "aluno", hasProperty("id", nullValue())
            ));
    }

    @Test
    public void cadastrarAlunoValido() throws Exception {

        mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Gabriel Oliveira")
                .param("matricula", "300005")
                .param("curso", "ADMINISTRACAO")
                .param("turno", "NOTURNO")
                .param("status", "ATIVO"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/alunos-adicionados"));

        Aluno resultado = alunoRepository
            .findByNomeContainingIgnoreCase("Gabriel Oliveira")
            .stream()
            .filter(aluno ->
                "300005".equals(aluno.getMatricula())
            )
            .findFirst()
            .orElseThrow();

        Assert.assertNotNull(resultado.getId());
        Assert.assertEquals("Gabriel Oliveira", resultado.getNome());
        Assert.assertEquals("300005", resultado.getMatricula());
        Assert.assertEquals(Status.ATIVO, resultado.getStatus());
        Assert.assertEquals(Curso.ADMINISTRACAO, resultado.getCurso());
        Assert.assertEquals(Turno.NOTURNO, resultado.getTurno());
    }
}
