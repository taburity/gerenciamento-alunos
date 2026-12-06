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
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAlunoPadrao() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        return aluno;
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = criarAlunoPadrao();
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("111111");

        Aluno alunoInativo = criarAlunoPadrao();
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("222222");

        this.alunoRepository.save(alunoAtivo);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();

        boolean achouAtivo = false;
        boolean achouInativo = false;

        for (Aluno a : ativos) {
            Assert.assertEquals(Status.ATIVO, a.getStatus());
            if (a.getId().equals(alunoAtivo.getId())) {
                achouAtivo = true;
            }
            if (a.getId().equals(alunoInativo.getId())) {
                achouInativo = true;
            }
        }

        Assert.assertTrue(achouAtivo);
        Assert.assertFalse(achouInativo);
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = criarAlunoPadrao();
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("333333");

        Aluno alunoInativo = criarAlunoPadrao();
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("444444");

        this.alunoRepository.save(alunoAtivo);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        boolean achouInativo = false;
        boolean achouAtivo = false;

        for (Aluno a : inativos) {
            Assert.assertEquals(Status.INATIVO, a.getStatus());
            if (a.getId().equals(alunoInativo.getId())) {
                achouInativo = true;
            }
            if (a.getId().equals(alunoAtivo.getId())) {
                achouAtivo = true;
            }
        }

        Assert.assertTrue(achouInativo);
        Assert.assertFalse(achouAtivo);
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = criarAlunoPadrao();
        aluno.setNome("Carlos Eduardo");
        this.alunoRepository.save(aluno);

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("carlos");

        boolean achou = false;
        for (Aluno a : encontrados) {
            if (a.getId().equals(aluno.getId())) {
                achou = true;
            }
        }

        Assert.assertTrue(achou);
    }

    @Test
    public void deleteById() {
        Aluno aluno = criarAlunoPadrao();
        this.alunoRepository.save(aluno);

        this.alunoRepository.deleteById(aluno.getId());

        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.alunoRepository.findById(aluno.getId()).get();
        });
    }
}