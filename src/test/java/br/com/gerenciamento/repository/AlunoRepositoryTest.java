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
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(properties = "spring.datasource.url=jdbc:hsqldb:mem:alunoRepositoryTest")
@Transactional
public class AlunoRepositoryTest {
    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.DIREITO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void findByStatusAtivoRetornaApenasAlunosAtivos() {
        Aluno ativo = this.alunoRepository.save(criarAluno("Lucas Ativo", "3001", Status.ATIVO));
        Aluno inativo = this.alunoRepository.save(criarAluno("Lara Inativa", "3002", Status.INATIVO));

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();

        Assert.assertTrue(ativos.stream().anyMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertTrue(ativos.stream().noneMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus() == Status.ATIVO));
    }

    @Test
    public void findByStatusInativoRetornaApenasAlunosInativos() {
        Aluno ativo = this.alunoRepository.save(criarAluno("Bruno Ativo", "3003", Status.ATIVO));
        Aluno inativo = this.alunoRepository.save(criarAluno("Bianca Inativa", "3004", Status.INATIVO));

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getId().equals(inativo.getId())));
        Assert.assertTrue(inativos.stream().noneMatch(a -> a.getId().equals(ativo.getId())));
        Assert.assertTrue(inativos.stream().allMatch(a -> a.getStatus() == Status.INATIVO));
    }

    @Test
    public void findByNomeContainingIgnoreCaseIgnoraMaiusculas() {
        Aluno aluno = this.alunoRepository.save(criarAluno("Fernanda Montenegro", "3005", Status.ATIVO));

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("MONTENEGRO");

        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getId().equals(aluno.getId())));
    }

    @Test
    public void findByNomeContainingIgnoreCaseSemCorrespondenciaRetornaListaVazia() {
        this.alunoRepository.save(criarAluno("Gustavo Lima", "3006", Status.ATIVO));

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("xyzNomeInexistente");

        Assert.assertTrue(resultado.isEmpty());
    }
}
