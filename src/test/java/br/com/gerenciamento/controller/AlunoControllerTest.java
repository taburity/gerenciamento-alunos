package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;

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


    @Test
    public void pesquisarAlunoComNomeVazioRetornaListaCompleta() throws Exception {

        mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"))
                .andExpect(model().attributeExists("ListaDeAlunos"));
    }


    @Test
    public void acessarPaginaInserirAlunoRetornaViewCorreta() throws Exception {

        mockMvc.perform(get("/inserirAlunos"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/formAluno"))
                .andExpect(model().attributeExists("aluno"));
    }


    @Test
    public void acessarListaAlunosRetornaView() throws Exception {

        mockMvc.perform(get("/alunos-adicionados"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/listAlunos"))
                .andExpect(model().attributeExists("alunosList"));
    }


    @Test
    public void pesquisarAlunoComNomeInexistenteRetornaSemErro() throws Exception {

        mockMvc.perform(post("/pesquisar-aluno")
                        .param("nome", "AlunoQueNaoExiste"))
                .andExpect(status().isOk())
                .andExpect(view().name("Aluno/pesquisa-resultado"));
    }
}
