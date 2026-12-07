package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

// AFTER_CLASS descarta o banco em memoria ao final: como este teste apaga
// registros, isso evita afetar o AlunoServiceTest.getById (que assume id 1).
@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        this.alunoRepository.deleteAll();
    }

    private Aluno novoAluno(String nome, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123456");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void findByStatusAtivoRetornaApenasAlunosAtivos() {
        Aluno ativo = this.alunoRepository.save(novoAluno("Aluno Ativo", Status.ATIVO));
        this.alunoRepository.save(novoAluno("Aluno Inativo", Status.INATIVO));

        List<Aluno> resultado = this.alunoRepository.findByStatusAtivo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(ativo.getId(), resultado.get(0).getId());
        Assert.assertEquals(Status.ATIVO, resultado.get(0).getStatus());
    }

    @Test
    public void findByStatusInativoRetornaApenasAlunosInativos() {
        this.alunoRepository.save(novoAluno("Aluno Ativo", Status.ATIVO));
        Aluno inativo = this.alunoRepository.save(novoAluno("Aluno Inativo", Status.INATIVO));

        List<Aluno> resultado = this.alunoRepository.findByStatusInativo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(inativo.getId(), resultado.get(0).getId());
        Assert.assertEquals(Status.INATIVO, resultado.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCaseEncontraPorParteDoNome() {
        this.alunoRepository.save(novoAluno("Joao da Silva", Status.ATIVO));
        this.alunoRepository.save(novoAluno("Maria Souza", Status.ATIVO));

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("SILVA");

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Joao da Silva", resultado.get(0).getNome());
    }

    @Test
    public void deleteByIdRemoveAluno() {
        Aluno aluno = this.alunoRepository.save(novoAluno("Aluno Remover", Status.ATIVO));
        Assert.assertTrue(this.alunoRepository.findById(aluno.getId()).isPresent());

        this.alunoRepository.deleteById(aluno.getId());

        Assert.assertFalse(this.alunoRepository.findById(aluno.getId()).isPresent());
    }
}
