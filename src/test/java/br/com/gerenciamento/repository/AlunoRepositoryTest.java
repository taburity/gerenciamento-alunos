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
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Camila Souza");
        ativo.setTurno(Turno.NOTURNO);
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("111222");
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Diego Martins");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("333444");
        this.alunoRepository.save(inativo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertFalse(ativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
    }

    @Test
    public void findByStatusInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Eduardo Nunes");
        ativo.setTurno(Turno.NOTURNO);
        ativo.setCurso(Curso.ADMINISTRACAO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("555666");
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Fernanda Dias");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("777888");
        this.alunoRepository.save(inativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertFalse(inativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Pereira");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("222333");
        this.alunoRepository.save(aluno);

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("gabriel");
        Assert.assertFalse(encontrados.isEmpty());
        Assert.assertTrue(encontrados.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void saveEFindById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Helena Castro");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("444555");
        Aluno salvo = this.alunoRepository.save(aluno);

        Optional<Aluno> encontrado = this.alunoRepository.findById(salvo.getId());
        Assert.assertTrue(encontrado.isPresent());
        Assert.assertTrue(encontrado.get().getNome().equals("Helena Castro"));
    }
}