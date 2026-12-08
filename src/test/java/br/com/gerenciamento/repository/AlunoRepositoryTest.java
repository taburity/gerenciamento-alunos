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
import org.springframework.test.context.junit4.SpringRunner;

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

    private Aluno criarAluno(String nome, String matricula, Status status) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    //  salva um ativo E um inativo e confere que só o ativo retorna
    @Test
    public void findByStatusAtivoRetornaApenasAtivos() {
        Aluno ativo = criarAluno("Ana Ativa", "100001", Status.ATIVO);
        Aluno inativo = criarAluno("Carlos Inativo", "100002", Status.INATIVO);
        alunoRepository.save(ativo);
        alunoRepository.save(inativo);

        List<Aluno> resultado = alunoRepository.findByStatusAtivo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Ana Ativa", resultado.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, resultado.get(0).getStatus());
    }

    @Test
    public void findByStatusInativoRetornaApenasInativos() {
        alunoRepository.save(criarAluno("Ana Ativa", "100001", Status.ATIVO));
        alunoRepository.save(criarAluno("Carlos Inativo", "100002", Status.INATIVO));

        List<Aluno> resultado = alunoRepository.findByStatusInativo();

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(Status.INATIVO, resultado.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCaseEncontraIgnorandoMaiusculas() {
        alunoRepository.save(criarAluno("Maira Silva", "100003", Status.ATIVO));
        alunoRepository.save(criarAluno("Flavio Farias", "100004", Status.ATIVO));

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("silva");

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Maira Silva", resultado.get(0).getNome());
    }

    @Test
    public void saveEFindByIdRetornaAlunoSalvo() {
        Aluno aluno = alunoRepository.save(criarAluno("Helena Barbosa", "100005", Status.ATIVO));

        Optional<Aluno> retorno = alunoRepository.findById(aluno.getId());

        Assert.assertTrue(retorno.isPresent());
        Assert.assertEquals("Helena Barbosa", retorno.get().getNome());
    }

    @Test
    public void deleteByIdRemoveAluno() {
        Aluno aluno = alunoRepository.save(criarAluno("Laura Maria", "100006", Status.ATIVO));

        alunoRepository.deleteById(aluno.getId());

        Assert.assertFalse(alunoRepository.findById(aluno.getId()).isPresent());
    }
}
