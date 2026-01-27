package com.ufape.gerenciamento_alunos.service;

import com.ufape.gerenciamento_alunos.model.Aluno;
import com.ufape.gerenciamento_alunos.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Teste Unitário #1: AlunoServiceTest
 * Testa as funcionalidades do serviço de gerenciamento de alunos
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Testes Unitários - AlunoService")
class AlunoServiceTest {

    @Mock
    private AlunoRepository alunoRepository;

    @InjectMocks
    private AlunoService alunoService;

    private Aluno aluno;

    @BeforeEach
    void setUp() {
        aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("João Silva");
        aluno.setMatricula("2024001");
        aluno.setEmail("joao.silva@ufape.edu.br");
        aluno.setCurso("Ciência da Computação");
    }

    @Test
    @DisplayName("Deve salvar um aluno com sucesso")
    void deveSalvarAlunoComSucesso() {
        when(alunoRepository.existsByMatricula(anyString())).thenReturn(false);
        when(alunoRepository.save(any(Aluno.class))).thenReturn(aluno);

        Aluno resultado = alunoService.salvarAluno(aluno);

        assertNotNull(resultado);
        assertEquals("João Silva", resultado.getNome());
        assertEquals("2024001", resultado.getMatricula());
        verify(alunoRepository, times(1)).save(any(Aluno.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao salvar aluno com nome vazio")
    void deveLancarExcecaoAoSalvarAlunoComNomeVazio() {
        aluno.setNome("");

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> alunoService.salvarAluno(aluno)
        );
        assertEquals("Nome do aluno não pode ser vazio", exception.getMessage());
        verify(alunoRepository, never()).save(any(Aluno.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao salvar aluno com matrícula duplicada")
    void deveLancarExcecaoAoSalvarAlunoComMatriculaDuplicada() {
        when(alunoRepository.existsByMatricula(anyString())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> alunoService.salvarAluno(aluno)
        );
        assertEquals("Matrícula já cadastrada", exception.getMessage());
        verify(alunoRepository, never()).save(any(Aluno.class));
    }

    @Test
    @DisplayName("Deve listar todos os alunos")
    void deveListarTodosOsAlunos() {
        Aluno aluno2 = new Aluno();
        aluno2.setId(2L);
        aluno2.setNome("Maria Santos");
        aluno2.setMatricula("2024002");
        aluno2.setEmail("maria.santos@ufape.edu.br");

        List<Aluno> alunos = Arrays.asList(aluno, aluno2);
        when(alunoRepository.findAll()).thenReturn(alunos);

        List<Aluno> resultado = alunoService.listarTodos();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        verify(alunoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar aluno por ID")
    void deveBuscarAlunoPorId() {
        when(alunoRepository.findById(1L)).thenReturn(Optional.of(aluno));

        Optional<Aluno> resultado = alunoService.buscarPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals("João Silva", resultado.get().getNome());
        verify(alunoRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve buscar aluno por matrícula")
    void deveBuscarAlunoPorMatricula() {
        when(alunoRepository.findByMatricula("2024001")).thenReturn(Optional.of(aluno));

        Optional<Aluno> resultado = alunoService.buscarPorMatricula("2024001");

        assertTrue(resultado.isPresent());
        assertEquals("2024001", resultado.get().getMatricula());
        verify(alunoRepository, times(1)).findByMatricula("2024001");
    }

    @Test
    @DisplayName("Deve deletar aluno com sucesso")
    void deveDeletarAlunoComSucesso() {
        when(alunoRepository.existsById(1L)).thenReturn(true);
        doNothing().when(alunoRepository).deleteById(1L);

        assertDoesNotThrow(() -> alunoService.deletarAluno(1L));

        verify(alunoRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar aluno inexistente")
    void deveLancarExcecaoAoDeletarAlunoInexistente() {
        when(alunoRepository.existsById(99L)).thenReturn(false);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> alunoService.deletarAluno(99L)
        );
        assertEquals("Aluno não encontrado", exception.getMessage());
        verify(alunoRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Deve atualizar aluno com sucesso")
    void deveAtualizarAlunoComSucesso() {
        Aluno alunoAtualizado = new Aluno();
        alunoAtualizado.setNome("João Silva Atualizado");
        alunoAtualizado.setEmail("joao.novo@ufape.edu.br");
        alunoAtualizado.setCurso("Engenharia de Software");

        when(alunoRepository.findById(1L)).thenReturn(Optional.of(aluno));
        when(alunoRepository.save(any(Aluno.class))).thenReturn(aluno);

        Aluno resultado = alunoService.atualizarAluno(1L, alunoAtualizado);

        assertNotNull(resultado);
        verify(alunoRepository, times(1)).save(any(Aluno.class));
    }
}