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
    public void save() {
        Aluno aluno = new Aluno();
        aluno.setNome("Marcos Silva");
        aluno.setMatricula("12345");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);

        this.alunoRepository.save(aluno);

        Assert.assertNotNull(aluno.getId());
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Julia Souza");
        alunoAtivo.setMatricula("54321");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(alunoAtivo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
        Assert.assertEquals(Status.ATIVO, ativos.get(ativos.size() - 1).getStatus());
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Ricardo Lima");
        alunoInativo.setMatricula("99988");
        alunoInativo.setCurso(Curso.DIREITO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
        Assert.assertEquals(Status.INATIVO, inativos.get(inativos.size() - 1).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Fernanda Oliveira");
        aluno.setMatricula("77766");
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(aluno);


        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("fernanda");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.get(0).getNome().equalsIgnoreCase("Fernanda Oliveira"));
    }
}
