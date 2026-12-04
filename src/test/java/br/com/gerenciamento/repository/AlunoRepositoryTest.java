
package br.com.gerenciamento.repository;

import java.util.List;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(
    classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD
)
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(
            String nome, String matricula, Status status) {

        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(status);

        return aluno;
    }

    @Test
    public void buscarApenasAlunosAtivos() {

        Aluno ativo = alunoRepository.save(
            criarAluno("Mariana Silva", "200001", Status.ATIVO)
        );

        Aluno inativo = alunoRepository.save(
            criarAluno("Carlos Souza", "200002", Status.INATIVO)
        );

        List<Aluno> resultado =
            alunoRepository.findByStatusAtivo();

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(resultado.stream().allMatch(
            aluno -> aluno.getStatus() == Status.ATIVO
        ));

        Assert.assertTrue(resultado.stream().anyMatch(
            aluno -> aluno.getId().equals(ativo.getId())
        ));

        Assert.assertFalse(resultado.stream().anyMatch(
            aluno -> aluno.getId().equals(inativo.getId())
        ));
    }

    @Test
    public void buscarApenasAlunosInativos() {

        Aluno ativo = alunoRepository.save(
            criarAluno("Fernanda Lima", "200003", Status.ATIVO)
        );

        Aluno inativo = alunoRepository.save(
            criarAluno("Roberto Alves", "200004", Status.INATIVO)
        );

        List<Aluno> resultado =
            alunoRepository.findByStatusInativo();

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(resultado.stream().allMatch(
            aluno -> aluno.getStatus() == Status.INATIVO
        ));

        Assert.assertTrue(resultado.stream().anyMatch(
            aluno -> aluno.getId().equals(inativo.getId())
        ));

        Assert.assertFalse(resultado.stream().anyMatch(
            aluno -> aluno.getId().equals(ativo.getId())
        ));
    }

    @Test
    public void buscarAlunoPorNomeIgnorandoMaiusculas() {

        Aluno esperado = alunoRepository.save(
            criarAluno("Patricia Almeida", "200005", Status.ATIVO)
        );

        Aluno outro = alunoRepository.save(
            criarAluno("Ricardo Santos", "200006", Status.ATIVO)
        );

        List<Aluno> resultado =
            alunoRepository.findByNomeContainingIgnoreCase(
                "pAtRiCiA"
            );

        Assert.assertFalse(resultado.isEmpty());

        Assert.assertTrue(resultado.stream().anyMatch(
            aluno -> aluno.getId().equals(esperado.getId())
        ));

        Assert.assertFalse(resultado.stream().anyMatch(
            aluno -> aluno.getId().equals(outro.getId())
        ));
    }

    @Test
    public void atualizarStatusDoAluno() {

        Aluno aluno = alunoRepository.save(
            criarAluno("Gabriel Oliveira", "200007", Status.ATIVO)
        );

        Long id = aluno.getId();

        aluno.setStatus(Status.INATIVO);

        alunoRepository.saveAndFlush(aluno);

        Aluno resultado = alunoRepository.findById(id)
            .orElseThrow();

        Assert.assertEquals(id, resultado.getId());
        Assert.assertEquals(Status.INATIVO, resultado.getStatus());
        Assert.assertEquals("Gabriel Oliveira", resultado.getNome());
        Assert.assertEquals("200007", resultado.getMatricula());
    }
}
