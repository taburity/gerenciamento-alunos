package br.com.gerenciamento.controller;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Before
    public void setup() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void pesquisarAlunoComNomeVazio() throws Exception {
        // Obrigatório: Testar POST /pesquisar-aluno enviando parâmetro vazio
        // Verificando que o controller retorna status 200 (OK) e a view esperada
        this.mockMvc.perform(MockMvcRequestBuilders.post("/pesquisar-aluno")
                .param("nome", ""))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/pesquisa-resultado"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("ListaDeAlunos"));
    }

    @Test
    public void acessarInserirAlunosForm() throws Exception {
        // Testando a rota GET de exibição do formulário de cadastro
        this.mockMvc.perform(MockMvcRequestBuilders.get("/inserirAlunos"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/formAluno"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("aluno"));
    }

    @Test
    public void acessarAlunosAdicionadosList() throws Exception {
        // Testando a listagem de alunos adicionados
        this.mockMvc.perform(MockMvcRequestBuilders.get("/alunos-adicionados"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/listAlunos"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("alunosList"));
    }

    @Test
    public void acessarAlunosAtivosFiltro() throws Exception {
        // Testando a visualização de alunos ativos
        this.mockMvc.perform(MockMvcRequestBuilders.get("/alunos-ativos"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.view().name("Aluno/alunos-ativos"))
                .andExpect(MockMvcResultMatchers.model().attributeExists("alunosAtivos"));
    }
}