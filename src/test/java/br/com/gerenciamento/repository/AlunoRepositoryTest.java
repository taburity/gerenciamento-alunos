package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Test;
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

    @Test
    public void findByStatusAtivo(){
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Ativo");
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("12345");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.CONTABILIDADE);
        this.alunoRepository.save(aluno);

        List<Aluno> alunosAtivos = this.alunoRepository.findByStatusAtivo();

        Assert.assertFalse(alunosAtivos.isEmpty());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
    }

    @Test
    public void findByStatusInativo(){
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Inativo");
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("123");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        this.alunoRepository.save(aluno);

        List<Aluno> alunosInativos = this.alunoRepository.findByStatusInativo();

        Assert.assertFalse(alunosInativos.isEmpty());
        Assert.assertEquals(Status.INATIVO, alunosInativos.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCase(){
        Aluno aluno = new Aluno();
        aluno.setNome("Maria Correia");
        aluno.setMatricula("1234");
        aluno.setStatus(Status.ATIVO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("maria");

        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.get(0).getNome().contains("Maria Correia"));
    }

    @Test
    public void saveAluno(){
        Aluno aluno = new Aluno();
        aluno.setNome("Teste");
        aluno.setMatricula("111");
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);

        Aluno alunoSalvo = this.alunoRepository.save(aluno);

        Assert.assertNotNull(alunoSalvo.getId());
    }
}
