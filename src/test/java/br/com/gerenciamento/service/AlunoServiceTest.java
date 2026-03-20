package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }

    @Test
    public void findByStatusAtivo() {
        AlunoRepository alunoRepository = mock(AlunoRepository.class);
        ServiceAluno serviceAluno = criarServiceUnitario(alunoRepository);
        List<Aluno> alunosAtivos = List.of(
                criarAluno("Carlos Silva", Status.ATIVO),
                criarAluno("Marina Costa", Status.ATIVO)
        );
        when(alunoRepository.findByStatusAtivo()).thenReturn(alunosAtivos);

        List<Aluno> resultado = serviceAluno.findByStatusAtivo();

        Assert.assertEquals(2, resultado.size());
        Assert.assertTrue(resultado.stream().allMatch(aluno -> aluno.getStatus().equals(Status.ATIVO)));
        verify(alunoRepository).findByStatusAtivo();
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        AlunoRepository alunoRepository = mock(AlunoRepository.class);
        ServiceAluno serviceAluno = criarServiceUnitario(alunoRepository);
        List<Aluno> alunosEncontrados = List.of(criarAluno("Fernanda Souza", Status.ATIVO));
        when(alunoRepository.findByNomeContainingIgnoreCase("fern")).thenReturn(alunosEncontrados);

        List<Aluno> resultado = serviceAluno.findByNomeContainingIgnoreCase("fern");

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Fernanda Souza", resultado.get(0).getNome());
        verify(alunoRepository).findByNomeContainingIgnoreCase("fern");
    }

    @Test
    public void findByStatusInativo() {
        AlunoRepository alunoRepository = mock(AlunoRepository.class);
        ServiceAluno serviceAluno = criarServiceUnitario(alunoRepository);
        List<Aluno> alunosInativos = List.of(criarAluno("Patricia Costa", Status.INATIVO));
        when(alunoRepository.findByStatusInativo()).thenReturn(alunosInativos);

        List<Aluno> resultado = serviceAluno.findByStatusInativo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Patricia Costa", resultado.get(0).getNome());
        verify(alunoRepository).findByStatusInativo();
    }

    @Test
    public void findAll() {
        AlunoRepository alunoRepository = mock(AlunoRepository.class);
        ServiceAluno serviceAluno = criarServiceUnitario(alunoRepository);
        List<Aluno> alunos = List.of(
                criarAluno("Juliana Ribeiro", Status.ATIVO),
                criarAluno("Gabriel Nunes", Status.ATIVO)
        );
        when(alunoRepository.findAll()).thenReturn(alunos);

        List<Aluno> resultado = serviceAluno.findAll();

        Assert.assertEquals(2, resultado.size());
        Assert.assertSame(alunos, resultado);
        verify(alunoRepository).findAll();
    }

    private ServiceAluno criarServiceUnitario(AlunoRepository alunoRepository) {
        ServiceAluno serviceAluno = new ServiceAluno();
        ReflectionTestUtils.setField(serviceAluno, "alunoRepository", alunoRepository);
        return serviceAluno;
    }

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setMatricula("MAT123");
        return aluno;
    }
}
