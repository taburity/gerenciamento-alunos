package com.ufape.gerenciamento_alunos.service;

import com.ufape.gerenciamento_alunos.model.Aluno;
import com.ufape.gerenciamento_alunos.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste Unitário #3: AlunoRepositoryTest
 * Testa as operações do repositório de alunos
 */
@DataJpaTest
@DisplayName("Testes Unitários - AlunoRepository")
class AlunoRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno aluno;

    @BeforeEach
    void setUp() {
        aluno = new Aluno();
        aluno.setNome("Carlos Souza");
        aluno.setMatricula("2024003");
        aluno.setEmail("carlos.souza@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
    }

    @Test
    @DisplayName("Deve salvar um aluno no banco de dados")
    void deveSalvarAlunoNoBancoDeDados() {
        Aluno alunoSalvo = alunoRepository.save(aluno);

        assertNotNull(alunoSalvo.getId());
        assertEquals("Carlos Souza", alunoSalvo.getNome());
        assertEquals("2024003", alunoSalvo.getMatricula());
    }

    @Test
    @DisplayName("Deve encontrar aluno por matrícula")
    void deveEncontrarAlunoPorMatricula() {
        entityManager.persist(aluno);
        entityManager.flush();

        Optional<Aluno> resultado = alunoRepository.findByMatricula("2024003");

        assertTrue(resultado.isPresent());
        assertEquals("Carlos Souza", resultado.get().getNome());
        assertEquals("2024003", resultado.get().getMatricula());
    }

    @Test
    @DisplayName("Deve retornar vazio ao buscar matrícula inexistente")
    void deveRetornarVazioAoBuscarMatriculaInexistente() {
        Optional<Aluno> resultado = alunoRepository.findByMatricula("9999999");

        assertFalse(resultado.isPresent());
    }

    @Test
    @DisplayName("Deve verificar se matrícula existe")
    void deveVerificarSeMatriculaExiste() {
        entityManager.persist(aluno);
        entityManager.flush();

        boolean existe = alunoRepository.existsByMatricula("2024003");

        assertTrue(existe);
    }

    @Test
    @DisplayName("Deve retornar false para matrícula inexistente")
    void deveRetornarFalseParaMatriculaInexistente() {
        boolean existe = alunoRepository.existsByMatricula("9999999");

        assertFalse(existe);
    }

    @Test
    @DisplayName("Deve listar todos os alunos")
    void deveListarTodosOsAlunos() {
        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ana Paula");
        aluno2.setMatricula("2024004");
        aluno2.setEmail("ana.paula@ufape.edu.br");
        aluno2.setCurso("Engenharia de Software");

        entityManager.persist(aluno);
        entityManager.persist(aluno2);
        entityManager.flush();

        List<Aluno> alunos = alunoRepository.findAll();

        assertEquals(2, alunos.size());
    }

    @Test
    @DisplayName("Deve buscar aluno por ID")
    void deveBuscarAlunoPorId() {
        Aluno alunoSalvo = entityManager.persist(aluno);
        entityManager.flush();

        Optional<Aluno> resultado = alunoRepository.findById(alunoSalvo.getId());

        assertTrue(resultado.isPresent());
        assertEquals("Carlos Souza", resultado.get().getNome());
    }

    @Test
    @DisplayName("Deve deletar aluno do banco de dados")
    void deveDeletarAlunoDoBancoDeDados() {
        Aluno alunoSalvo = entityManager.persist(aluno);
        entityManager.flush();
        Long id = alunoSalvo.getId();

        alunoRepository.deleteById(id);
        Optional<Aluno> resultado = alunoRepository.findById(id);

        assertFalse(resultado.isPresent());
    }

    @Test
    @DisplayName("Deve atualizar dados do aluno")
    void deveAtualizarDadosDoAluno() {
        Aluno alunoSalvo = entityManager.persist(aluno);
        entityManager.flush();

        alunoSalvo.setNome("Carlos Souza Atualizado");
        alunoSalvo.setEmail("carlos.novo@ufape.edu.br");
        Aluno alunoAtualizado = alunoRepository.save(alunoSalvo);

        assertEquals("Carlos Souza Atualizado", alunoAtualizado.getNome());
        assertEquals("carlos.novo@ufape.edu.br", alunoAtualizado.getEmail());
    }

    @Test
    @DisplayName("Deve garantir unicidade da matrícula")
    void deveGarantirUnicidadeDaMatricula() {
        entityManager.persist(aluno);
        entityManager.flush();

        Aluno alunoDuplicado = new Aluno();
        alunoDuplicado.setNome("Outro Aluno");
        alunoDuplicado.setMatricula("2024003");
        alunoDuplicado.setEmail("outro@ufape.edu.br");

        assertThrows(Exception.class, () -> {
            alunoRepository.save(alunoDuplicado);
            entityManager.flush();
        });
    }
}