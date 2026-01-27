package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import jakarta.validation.ConstraintViolationException;

import java.util.NoSuchElementException;
import java.util.List;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void setUp() {
        alunoRepository.deleteAll();
    }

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
    public void testDeleteById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Ricardo");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("12345");

        serviceAluno.save(aluno);
        
        Long id = aluno.getId();
        serviceAluno.deleteById(id);

        Assert.assertThrows(NoSuchElementException.class, () -> {
            serviceAluno.getById(id);
        });
    }

    @Test
    public void testFindAll() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardão");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("12345");
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ricardinho");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("123456");
        serviceAluno.save(aluno2);

        List<Aluno> listaAlunos = serviceAluno.findAll();

        Assert.assertEquals(2, listaAlunos.size());
    }

    @Test
    public void testFindByStatusInativo() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardão");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("12345");
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ricardinho");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("123456");
        serviceAluno.save(aluno2);

        boolean resultado = serviceAluno.findByStatusInativo()
            .stream()                      
            .allMatch(aluno -> aluno.getStatus() == Status.INATIVO);

        Assert.assertTrue(resultado);
    }

    @Test
    public void testFindByNomeContainingIgnoreCase() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardo Ricardão");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("12345");
        serviceAluno.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("RicArdO Ricardinho");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("123456");
        serviceAluno.save(aluno2);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("João Nascimento");
        aluno3.setTurno(Turno.NOTURNO);
        aluno3.setCurso(Curso.INFORMATICA);
        aluno3.setStatus(Status.INATIVO);
        aluno3.setMatricula("12345");
        serviceAluno.save(aluno3);

        Assert.assertEquals(2, serviceAluno.findByNomeContainingIgnoreCase("ricardo").size());
    }
}