package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;


@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @MockBean
    private AlunoRepository alunoRepository; //mock

    @Test
    public void getById() {//deu erro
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
    public void salvarSemNome() { //esse teste também deu erro mas não quis mexer
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> this.serviceAluno.save(aluno));
    }


    @Test
    public void findAll() {
        Mockito.when(alunoRepository.findAll())
                .thenReturn(Arrays.asList(new Aluno(), new Aluno()));

        List<Aluno> resultado = serviceAluno.findAll();

        Assert.assertEquals(2, resultado.size());
    }


    @Test(expected = NoSuchElementException.class)
    public void getByIdInexistente() {
        Mockito.when(alunoRepository.findById(1L))
                .thenReturn(Optional.empty());//preparando comportamento esperado ao chamar repo

        Assert.assertEquals(serviceAluno.getById(1L), List.of());//usando em service
    }


    @Test
    public void findByStatusAtivo() {
        Mockito.when(alunoRepository.findByStatusAtivo())
                .thenReturn(List.of(new Aluno()));//preparando comportamento esperado ao chamar repo

        List<Aluno> alunos = serviceAluno.findByStatusAtivo();//usando em service

        Assert.assertFalse(alunos.isEmpty());
    }

    @Test
    public void findByStatusInativo() {
        Mockito.when(alunoRepository.findByStatusInativo())
                .thenReturn(List.of(new Aluno()));//preparando comportamento esperado ao chamar repo

        List<Aluno> alunos = serviceAluno.findByStatusInativo();//usando em service

        Assert.assertFalse(alunos.isEmpty());
    }


    @Test
    public void findByNomeInexistente() {
        Mockito.when(alunoRepository.findByNomeContainingIgnoreCase("x"))
                .thenReturn(List.of());//preparando comportamento esperado ao chamar repo

        List<Aluno> alunos =
                serviceAluno.findByNomeContainingIgnoreCase("x");//usando em service

        Assert.assertTrue(alunos.isEmpty());
    }




}