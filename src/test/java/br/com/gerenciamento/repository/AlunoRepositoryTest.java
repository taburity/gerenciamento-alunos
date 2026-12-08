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
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Carlos Ativo");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("112345");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Marina Inativa");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("12346");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();

        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getId().equals(alunoAtivo.getId())));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getId().equals(alunoInativo.getId())));
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Pedro Ativo");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.DIREITO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("12347");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Sofia Inativa");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("12348");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        Assert.assertTrue(inativos.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getId().equals(alunoInativo.getId())));
        Assert.assertFalse(inativos.stream().anyMatch(a -> a.getId().equals(alunoAtivo.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Mendonca");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("12349");
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("MENDONCA");

        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCaseInexistente() {
        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("NomeInexistenteXYZ999");
        Assert.assertTrue(resultado.isEmpty());
    }
}
