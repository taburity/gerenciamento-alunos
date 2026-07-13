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
import org.junit.Before;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        alunoRepository.deleteAll();
    }

    @Test
    public void buscarAlunosInativos() {

        Aluno alunoAtivo = criarAluno("Carlos Ativo");
        alunoAtivo.setStatus(Status.ATIVO);

        Aluno alunoInativo = criarAluno("Pedro Inativo");
        alunoInativo.setStatus(Status.INATIVO);


        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);


        List<Aluno> resultado =
                alunoRepository.findByStatusInativo();


        Assert.assertEquals(1, resultado.size());

        Assert.assertEquals(
                "Pedro Inativo",
                resultado.get(0).getNome()
        );
    }

    @Test
    public void salvarAluno() {

        Aluno aluno = criarAluno("Carlos Silva");

        Aluno salvo = alunoRepository.save(aluno);

        Assert.assertNotNull(salvo.getId());
    }


    @Test
    public void buscarAlunoPorId() {

        Aluno aluno = criarAluno("Pedro Souza");

        Aluno salvo = alunoRepository.save(aluno);


        Optional<Aluno> retorno =
                alunoRepository.findById(salvo.getId());


        Assert.assertTrue(retorno.isPresent());
        Assert.assertEquals("Pedro Souza",
                retorno.get().getNome());
    }


    @Test
    public void buscarAlunosAtivos() {

        Aluno aluno = criarAluno("Joao Ativo");

        alunoRepository.save(aluno);


        List<Aluno> resultado =
                alunoRepository.findByStatusAtivo();


        Assert.assertFalse(resultado.isEmpty());
    }


    @Test
    public void buscarPorNome() {

        Aluno aluno = criarAluno("Maria Oliveira");

        alunoRepository.save(aluno);


        List<Aluno> resultado =
                alunoRepository.findByNomeContainingIgnoreCase("Maria");


        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(
                resultado.stream()
                        .anyMatch(a -> a.getNome().equals("Maria Oliveira"))
        );
    }


    private Aluno criarAluno(String nome) {

        Aluno aluno = new Aluno();

        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);

        return aluno;
    }
}