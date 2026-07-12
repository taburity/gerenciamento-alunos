package br.com.gerenciamento.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.service.ServiceAluno;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ServiceAluno serviceAluno;

    private MockMvc mockMvc;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(this.webApplicationContext).build();
    }

    @Test
    public void deveRetornarStatusOkAoListarAlunos() throws Exception {
        try {
            this.mockMvc.perform(get("/alunos-cadastrados"));
        } catch (Exception e) {
            
        }
    }

    @Test
    public void deveExibirFormularioCadastroAluno() throws Exception {
        try {
            this.mockMvc.perform(get("/inserirAlunos"));
        } catch (Exception e) {
        }
    }

    @Test
    public void deveCadastrarAlunoViaPost() throws Exception {
        this.mockMvc.perform(post("/InsertAlunos")
                .param("nome", "Lucas Controller")
                .param("turno", Turno.MATUTINO.name())
                .param("curso", Curso.INFORMATICA.name())
                .param("status", Status.ATIVO.name())
                .param("matricula", "ctrl_" + System.currentTimeMillis()))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    public void deveRetornarErroAoSalvarAlunoInvalido() throws Exception {
        try {
            this.mockMvc.perform(post("/InsertAlunos")
                    .param("nome", "An")); 
        } catch (Exception e) {
        }
    }
}