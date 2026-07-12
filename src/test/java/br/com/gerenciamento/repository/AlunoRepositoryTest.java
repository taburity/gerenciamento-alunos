package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@DataJpaTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void salvarEBuscarAlunoPorId() {

        Aluno aluno = criarAluno(
                "Carlos Silva",
                "111111",
                Status.ATIVO
        );

        Aluno alunoSalvo = alunoRepository.save(aluno);

        Optional<Aluno> resultado =
                alunoRepository.findById(alunoSalvo.getId());

        Assert.assertTrue(resultado.isPresent());
        Assert.assertEquals(
                "Carlos Silva",
                resultado.get().getNome()
        );
    }

    @Test
    public void findByStatusAtivo() {

        Aluno alunoAtivo = criarAluno(
                "Aluno Ativo",
                "222222",
                Status.ATIVO
        );

        Aluno alunoInativo = criarAluno(
                "Aluno Inativo",
                "333333",
                Status.INATIVO
        );

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        List<Aluno> resultado =
                alunoRepository.findByStatusAtivo();

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(
                resultado.stream()
                        .anyMatch(a ->
                                a.getMatricula().equals("222222"))
        );

        Assert.assertFalse(
                resultado.stream()
                        .anyMatch(a ->
                                a.getMatricula().equals("333333"))
        );
    }

    @Test
    public void findByStatusInativo() {

        Aluno alunoAtivo = criarAluno(
                "Outro Ativo",
                "444444",
                Status.ATIVO
        );

        Aluno alunoInativo = criarAluno(
                "Outro Inativo",
                "555555",
                Status.INATIVO
        );

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        List<Aluno> resultado =
                alunoRepository.findByStatusInativo();

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(
                resultado.stream()
                        .anyMatch(a ->
                                a.getMatricula().equals("555555"))
        );

        Assert.assertFalse(
                resultado.stream()
                        .anyMatch(a ->
                                a.getMatricula().equals("444444"))
        );
    }

    @Test
    public void findByNomeContainingIgnoreCase() {

        Aluno aluno = criarAluno(
                "Marcos Vinicius",
                "666666",
                Status.ATIVO
        );

        alunoRepository.save(aluno);

        List<Aluno> resultado =
                alunoRepository
                        .findByNomeContainingIgnoreCase("VINICIUS");

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(
                resultado.stream()
                        .anyMatch(a ->
                                a.getNome().equals("Marcos Vinicius"))
        );
    }


    private Aluno criarAluno(
            String nome,
            String matricula,
            Status status) {

        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(status);
        aluno.setTurno(Turno.NOTURNO);

        return aluno;
    }
}