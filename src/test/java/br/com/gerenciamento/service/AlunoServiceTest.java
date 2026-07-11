package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AlunoServiceTest {

    @Mock
    private AlunoRepository alunoRepository;

    @InjectMocks
    private ServiceAluno serviceAluno;

    @Test
    void deveRetornarAlunosPorNomeIgnorandoMaiusculasEMinusculas() {
        Aluno aluno = criarAluno(1L, "Vinicius", Status.ATIVO);
        when(alunoRepository.findByNomeContainingIgnoreCase("vinicius"))
                .thenReturn(List.of(aluno));

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("vinicius");

        assertEquals(1, resultado.size());
        assertEquals("Vinicius", resultado.get(0).getNome());
        verify(alunoRepository).findByNomeContainingIgnoreCase("vinicius");
    }

    @Test
    void deveRetornarTodosOsAlunos() {
        Aluno primeiro = criarAluno(1L, "Vinicius", Status.ATIVO);
        Aluno segundo = criarAluno(2L, "Mariana", Status.INATIVO);
        when(alunoRepository.findAll()).thenReturn(List.of(primeiro, segundo));

        List<Aluno> resultado = serviceAluno.findAll();

        assertEquals(2, resultado.size());
        verify(alunoRepository).findAll();
    }

    @Test
    void deveRetornarAlunoPorIdQuandoExistir() {
        Aluno aluno = criarAluno(1L, "Vinicius", Status.ATIVO);
        when(alunoRepository.findById(1L)).thenReturn(Optional.of(aluno));

        Aluno resultado = serviceAluno.getById(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Vinicius", resultado.getNome());
        verify(alunoRepository).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoAlunoNaoExistirPorId() {
        when(alunoRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> serviceAluno.getById(999L));
        verify(alunoRepository).findById(999L);
    }

    private Aluno criarAluno(Long id, String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setId(id);
        aluno.setNome(nome);
        aluno.setTurno(Turno.DIURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setMatricula("123456");
        return aluno;
    }
}