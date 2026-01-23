package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {
    @Autowired
    private AlunoRepository alunoRepository;

    @BeforeEach
    public void setup() {
        alunoRepository.deleteAll();
    }

    @Test
    public void salvarAluno(){
        Aluno aluno = new Aluno();
        aluno.setNome("João Francisco");
        aluno.setMatricula("123456");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        aluno.setCurso(Curso.INFORMATICA);

        Aluno alunoSalvo = alunoRepository.save(aluno);

        Assert.assertNotNull(alunoSalvo.getId());
        Assert.assertEquals("João Francisco", alunoSalvo.getNome());
    }

    @Test
    public void buscaPorNome(){
        Aluno aluno = new Aluno();
        aluno.setNome("João Francisco");
        aluno.setMatricula("123456");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        aluno.setCurso(Curso.INFORMATICA);

        aluno = alunoRepository.save(aluno);

        Aluno alunoSalvo = alunoRepository.getAlunoByNome(aluno.getNome());

        Assert.assertEquals("João Francisco", alunoSalvo.getNome());
    }

    @Test
    public void listaTodosOsAlunosCadastrados(){
        Aluno a1 = new Aluno();
        a1.setNome("João Francisco");
        a1.setMatricula("12345");
        a1.setTurno(Turno.MATUTINO);
        a1.setStatus(Status.ATIVO);
        a1.setCurso(Curso.INFORMATICA);

        alunoRepository.save(a1);

        Aluno a2 = new Aluno();
        a2.setNome("Caroline Simplicio");
        a2.setMatricula("23456");
        a2.setTurno(Turno.NOTURNO);
        a2.setStatus(Status.INATIVO);
        a2.setCurso(Curso.INFORMATICA);

        alunoRepository.save(a2);

        List<Aluno> lista = alunoRepository.findAll();

        Assert.assertEquals("Deve ter 2 alunos no banco", 2, lista.size());
    }

    @Test
    public void deletarAluno(){
        Aluno aluno = new Aluno();
        aluno.setNome("AlunoTeste");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setMatricula("12345");

        aluno = alunoRepository.save(aluno);

        Long id = aluno.getId();

        alunoRepository.deleteById(id);

        boolean existe = alunoRepository.existsById(id);
        Assert.assertFalse("O aluno não deve mais existir", existe);
    }
}
