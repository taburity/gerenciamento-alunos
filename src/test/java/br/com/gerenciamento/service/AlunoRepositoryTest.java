package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.repository.AlunoRepository;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)

@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusInativo(){
        Aluno ativo = new Aluno();
        ativo.setNome("Ativo");
        ativo.setTurno(Turno.NOTURNO);
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("111");

        Aluno inativo = new Aluno();
        inativo.setNome("Inativo");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("222");

        alunoRepository.save(ativo);
        alunoRepository.save(inativo);

        Assert.assertEquals(1, alunoRepository.findByStatusInativo().size());
    }

    @Test
    public void findByStatusAtivo(){
        Aluno ativo = new Aluno();
        ativo.setNome("Ativo");
        ativo.setTurno(Turno.NOTURNO);
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("111");
        alunoRepository.save(ativo);
        Assert.assertTrue(
                alunoRepository.findByStatusAtivo()
                        .stream()
                        .anyMatch(a -> a.getNome().equals("Ativo"))
        );
    }


    @Test
    public void findByNome(){
        Aluno aluno = new Aluno();
        aluno.setNome("Marcos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("222");
        alunoRepository.save(aluno);
        Assert.assertTrue(
                alunoRepository.findByNomeContainingIgnoreCase("mar")
                        .stream()
                        .anyMatch(a -> a.getNome().equals("Marcos"))
        );
    }


    @Test
    public void saveAluno(){
        Aluno aluno = new Aluno();
        aluno.setNome("Teste");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999");

        alunoRepository.save(aluno);

        Assert.assertNotNull(aluno.getId());
    }


}
