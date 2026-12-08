package br.com.gerenciamento.repository;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.enums.*;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository repository;

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return repository.save(aluno);
    }

    @Test
    public void buscarAlunosAtivos() {
        Aluno ativo = criarAluno("Mariana", "800001", Status.ATIVO);
        Aluno inativo = criarAluno("Carlos", "800002", Status.INATIVO);

        List<Aluno> resultado = repository.findByStatusAtivo();

        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertFalse(resultado.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertTrue(resultado.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void buscarAlunosInativos() {
        Aluno aluno = criarAluno("Beatriz", "800003", Status.INATIVO);
        Assert.assertTrue(repository.findByStatusInativo().stream()
            .anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void buscarPorNome() {
        Aluno aluno = criarAluno("Fernanda", "800004", Status.ATIVO);
        Assert.assertTrue(repository.findByNomeContainingIgnoreCase("fernanda")
            .stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void removerAluno() {
        Aluno aluno = criarAluno("Ricardo", "800005", Status.ATIVO);
        repository.deleteById(aluno.getId());
        Assert.assertFalse(repository.findById(aluno.getId()).isPresent());
    }
}
