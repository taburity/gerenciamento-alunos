package br.com.gerenciamento.repository;

import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

import jakarta.transaction.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void testFindByStatusAtivo() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardão");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("12345");
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ricardinho");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("123456");
        alunoRepository.save(aluno2);

        boolean resultado = alunoRepository.findByStatusAtivo()
            .stream()                      
            .allMatch(aluno -> aluno.getStatus() == Status.ATIVO);

        Assert.assertTrue(resultado);
    }

    @Test
    public void testFindByStatusInativo() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Ricardão");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.INATIVO);
        aluno1.setMatricula("12345");
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Ricardinho");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("123456");
        alunoRepository.save(aluno2);

        boolean resultado = alunoRepository.findByStatusInativo()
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
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("RicArdO Ricardinho");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.INFORMATICA);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("123456");
        alunoRepository.save(aluno2);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("João Nascimento");
        aluno3.setTurno(Turno.NOTURNO);
        aluno3.setCurso(Curso.INFORMATICA);
        aluno3.setStatus(Status.INATIVO);
        aluno3.setMatricula("12345");
        alunoRepository.save(aluno3);

        boolean resultado = alunoRepository.findByNomeContainingIgnoreCase("ricardo")
            .stream()
            .allMatch(aluno -> aluno.getNome().toLowerCase().contains("ricardo"));

        Assert.assertTrue(resultado);
    }

    @Test
    public void testFindByNomeContainingIgnoreCaseQuandoNaoExiste() {
        Assert.assertTrue(
            alunoRepository.findByNomeContainingIgnoreCase("pessoaInexistente").isEmpty()
        );
    }
}
