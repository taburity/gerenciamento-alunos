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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AlunoServiceTest {

    @Mock
    private AlunoRepository alunoRepository;

    @InjectMocks
    private ServiceAluno serviceAluno;

    @Test
    void deveRetornarAlunoQuandoNomeForEncontrado() {
        Aluno aluno = criarAluno("Maria Silva", Status.ATIVO);
        when(alunoRepository.findByNomeContainingIgnoreCase("Maria")).thenReturn(List.of(aluno));

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("Maria");

        assertEquals(1, resultado.size());
        assertEquals("Maria Silva", resultado.get(0).getNome());
        verify(alunoRepository, times(1)).findByNomeContainingIgnoreCase("Maria");
    }

    @Test
    void deveIgnorarMaiusculasEMinusculasNaPesquisa() {
        Aluno aluno = criarAluno("Joao Pereira", Status.ATIVO);
        when(alunoRepository.findByNomeContainingIgnoreCase("joao")).thenReturn(List.of(aluno));

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("joao");

        assertEquals(1, resultado.size());
        assertEquals("Joao Pereira", resultado.get(0).getNome());
        verify(alunoRepository, times(1)).findByNomeContainingIgnoreCase("joao");
    }

    @Test
    void deveRetornarListaVaziaQuandoNomeNaoForEncontrado() {
        when(alunoRepository.findByNomeContainingIgnoreCase("Inexistente")).thenReturn(List.of());

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("Inexistente");

        assertTrue(resultado.isEmpty());
        verify(alunoRepository, times(1)).findByNomeContainingIgnoreCase("Inexistente");
    }

    @Test
    void deveDelegarPesquisaComNomeVazioParaRepository() {
        Aluno aluno = criarAluno("Ana Souza", Status.ATIVO);
        when(alunoRepository.findByNomeContainingIgnoreCase("")).thenReturn(List.of(aluno));

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("");

        assertEquals(1, resultado.size());
        assertEquals("Ana Souza", resultado.get(0).getNome());
        verify(alunoRepository, times(1)).findByNomeContainingIgnoreCase("");
    }

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setTurno(Turno.NOTURNO);
        return aluno;
    }
}
