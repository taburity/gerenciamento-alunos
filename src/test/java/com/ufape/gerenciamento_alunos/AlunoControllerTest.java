package com.ufape.gerenciamento_alunos.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufape.gerenciamento_alunos.model.Aluno;
import com.ufape.gerenciamento_alunos.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Teste de Integração #1 e #2: AlunoControllerTest
 * Testa a integração completa do controlador de alunos com o banco de dados
 */
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Testes de Integração - AlunoController")
class AlunoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AlunoRepository alunoRepository;

    @BeforeEach
    void setUp() {
        alunoRepository.deleteAll();
    }

    @Test
    @DisplayName("Deve criar um novo aluno via API")
    void deveCriarNovoAlunoViaAPI() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Oliveira");
        aluno.setMatricula("2024005");
        aluno.setEmail("pedro.oliveira@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");

        mockMvc.perform(post("/api/alunos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(aluno)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Pedro Oliveira"))
                .andExpect(jsonPath("$.matricula").value("2024005"))
                .andExpect(jsonPath("$.email").value("pedro.oliveira@ufape.edu.br"));
    }

    @Test
    @DisplayName("Deve retornar erro ao criar aluno com matrícula duplicada")
    void deveRetornarErroAoCriarAlunoComMatriculaDuplicada() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Aluno 1");
        aluno1.setMatricula("2024006");
        aluno1.setEmail("aluno1@ufape.edu.br");
        aluno1.setCurso("Ciência da Computação");
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Aluno 2");
        aluno2.setMatricula("2024006");
        aluno2.setEmail("aluno2@ufape.edu.br");
        aluno2.setCurso("Engenharia de Software");

        mockMvc.perform(post("/api/alunos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(aluno2)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Deve listar todos os alunos via API")
    void deveListarTodosOsAlunosViaAPI() throws Exception {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Aluno 1");
        aluno1.setMatricula("2024007");
        aluno1.setEmail("aluno1@ufape.edu.br");
        aluno1.setCurso("Ciência da Computação");

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Aluno 2");
        aluno2.setMatricula("2024008");
        aluno2.setEmail("aluno2@ufape.edu.br");
        aluno2.setCurso("Engenharia de Software");

        alunoRepository.save(aluno1);
        alunoRepository.save(aluno2);

        mockMvc.perform(get("/api/alunos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].nome").value("Aluno 1"))
                .andExpect(jsonPath("$[1].nome").value("Aluno 2"));
    }

    @Test
    @DisplayName("Deve buscar aluno por ID via API")
    void deveBuscarAlunoPorIdViaAPI() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste Busca");
        aluno.setMatricula("2024009");
        aluno.setEmail("teste.busca@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
        Aluno alunoSalvo = alunoRepository.save(aluno);

        mockMvc.perform(get("/api/alunos/" + alunoSalvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Teste Busca"))
                .andExpect(jsonPath("$.matricula").value("2024009"));
    }

    @Test
    @DisplayName("Deve retornar 404 ao buscar aluno inexistente")
    void deveRetornar404AoBuscarAlunoInexistente() throws Exception {
        mockMvc.perform(get("/api/alunos/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Deve buscar aluno por matrícula via API")
    void deveBuscarAlunoPorMatriculaViaAPI() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste Matrícula");
        aluno.setMatricula("2024010");
        aluno.setEmail("teste.matricula@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
        alunoRepository.save(aluno);

        mockMvc.perform(get("/api/alunos/matricula/2024010"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Teste Matrícula"))
                .andExpect(jsonPath("$.matricula").value("2024010"));
    }

    @Test
    @DisplayName("Deve atualizar aluno via API")
    void deveAtualizarAlunoViaAPI() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Nome Original");
        aluno.setMatricula("2024011");
        aluno.setEmail("original@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
        Aluno alunoSalvo = alunoRepository.save(aluno);

        Aluno alunoAtualizado = new Aluno();
        alunoAtualizado.setNome("Nome Atualizado");
        alunoAtualizado.setEmail("atualizado@ufape.edu.br");
        alunoAtualizado.setCurso("Engenharia de Software");

        mockMvc.perform(put("/api/alunos/" + alunoSalvo.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(alunoAtualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Nome Atualizado"))
                .andExpect(jsonPath("$.email").value("atualizado@ufape.edu.br"));
    }

    @Test
    @DisplayName("Deve deletar aluno via API")
    void deveDeletarAlunoViaAPI() throws Exception {
        Aluno aluno = new Aluno();
        aluno.setNome("Teste Delete");
        aluno.setMatricula("2024012");
        aluno.setEmail("teste.delete@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
        Aluno alunoSalvo = alunoRepository.save(aluno);

        mockMvc.perform(delete("/api/alunos/" + alunoSalvo.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/alunos/" + alunoSalvo.getId()))
                .andExpect(status().isNotFound());
    }
}