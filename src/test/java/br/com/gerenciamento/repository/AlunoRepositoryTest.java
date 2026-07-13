package br.com.gerenciamento.repository;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.model.Aluno;
import org.junit.Assert;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusInativo(){
        Aluno aluno = new Aluno();
        aluno.setNome("Vitor");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("1111111");
        this.alunoRepository.save(aluno);


        Aluno aluno2 = new Aluno();
        aluno2.setNome("João Pedro");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.ENFERMAGEM);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("2222222");
        this.alunoRepository.save(aluno2);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertFalse(inativos.isEmpty());
        Assert.assertTrue(inativos.stream().allMatch(a -> a.getStatus().equals(Status.INATIVO)));
    }

    @Test
    public void findByStatusAtivo(){
        Aluno aluno = new Aluno();
        aluno.setNome("Chitãozinho");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("12121212");
        this.alunoRepository.save(aluno);


        Aluno aluno2 = new Aluno();
        aluno2.setNome("Xororó");
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setCurso(Curso.CONTABILIDADE);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("34343434");
        this.alunoRepository.save(aluno2);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertFalse(ativos.isEmpty());
        Assert.assertTrue(ativos.stream().allMatch(a -> a.getStatus().equals(Status.ATIVO)));
    }

    @Test
    public void findByNomeContainingIgnoreCase(){
        Aluno aluno = new Aluno();
        aluno.setNome("Silvio Santos");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("99999999");
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("SILVIO");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertTrue(resultado.stream().anyMatch(a -> a.getNome().equals("Silvio Santos")));
    }

    @Test
    public void saveAndFindById(){
        Aluno aluno = new Aluno();
        aluno.setNome("Cristiano Ronaldo");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("77777777");
        Aluno salvo = this.alunoRepository.save(aluno);

        java.util.Optional<Aluno> encontrado = this.alunoRepository.findById(salvo.getId());
        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Cristiano Ronaldo", encontrado.get().getNome());
    }
}
