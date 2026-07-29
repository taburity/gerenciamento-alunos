package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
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
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("MAT" + System.nanoTime());
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void findByStatusInativoReturnsOnlyInativos() {
        alunoRepository.save(criarAluno("Aluno Ativo", Status.ATIVO));
        alunoRepository.save(criarAluno("Aluno Inativo", Status.INATIVO));

        List<Aluno> inativos = alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCaseReturnsMatchingAlunos() {
        alunoRepository.save(criarAluno("Carlos Silva", Status.ATIVO));
        alunoRepository.save(criarAluno("Marcos", Status.ATIVO));
        alunoRepository.save(criarAluno("Carlos Alberto", Status.ATIVO));

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("carlos");
        Assert.assertEquals(2, resultado.size());
    }

    @Test
    public void findByStatusAtivoReturnsOnlyAtivos() {
        alunoRepository.save(criarAluno("Ativo 1", Status.ATIVO));
        alunoRepository.save(criarAluno("Inativo 1", Status.INATIVO));

        List<Aluno> ativos = alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
    }

    @Test
    public void saveAndFindAllPersistsAluno() {
        Aluno aluno = criarAluno("Aluno Persistido", Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> todos = alunoRepository.findAll();
        Assert.assertTrue(todos.stream().anyMatch(a -> "Aluno Persistido".equals(a.getNome())));
    }
}

