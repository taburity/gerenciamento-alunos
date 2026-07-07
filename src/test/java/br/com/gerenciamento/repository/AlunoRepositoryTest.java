package br.com.gerenciamento.repository;

import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusInativo() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setId(10L);
        alunoInativo.setNome("Pedro");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("5687932");
        this.alunoRepository.save(alunoInativo);

        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setId(11L);
        alunoAtivo.setNome("João Alves");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("222222");
        this.alunoRepository.save(alunoAtivo);

        List<Aluno> listaInativos = this.alunoRepository.findByStatusInativo();

        Assert.assertFalse(listaInativos.isEmpty());
        for (Aluno aluno : listaInativos) {
            Assert.assertEquals(Status.INATIVO, aluno.getStatus());
        }
    }

    @Test
    public void findByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setId(12L);
        aluno.setNome("Maria");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("333333");
        this.alunoRepository.save(aluno);

        List<Aluno> listaAtivos = this.alunoRepository.findByStatusAtivo();
        Assert.assertFalse(listaAtivos.isEmpty());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setId(13L);
        aluno.setNome("Ana Carolina");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("444444");
        this.alunoRepository.save(aluno);

        List<Aluno> lista = this.alunoRepository.findByNomeContainingIgnoreCase("carolina");
        Assert.assertFalse(lista.isEmpty());
    }

    @Test
    public void findAll() {
        Aluno aluno = new Aluno();
        aluno.setId(14L);
        aluno.setNome("Lucas");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("555555");
        this.alunoRepository.save(aluno);

        List<Aluno> lista = this.alunoRepository.findAll();
        Assert.assertFalse(lista.isEmpty());
    }
}
