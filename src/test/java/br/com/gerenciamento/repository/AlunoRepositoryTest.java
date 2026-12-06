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

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void findByStatusAtivo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Lucas Ativo Repo");
        ativo.setTurno(Turno.MATUTINO);
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("700001");
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Pedro Inativo Repo");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.INFORMATICA);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("700002");
        this.alunoRepository.save(inativo);

        List<Aluno> listaAtivos = this.alunoRepository.findByStatusAtivo();

        Assert.assertTrue(listaAtivos.stream().anyMatch(a -> a.getNome().equals("Lucas Ativo Repo")));
        Assert.assertFalse(listaAtivos.stream().anyMatch(a -> a.getNome().equals("Pedro Inativo Repo")));
    }

    @Test
    public void findByStatusInativo() {
        Aluno inativo = new Aluno();
        inativo.setNome("Julia Inativa Repo");
        inativo.setTurno(Turno.NOTURNO);
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("700003");
        this.alunoRepository.save(inativo);

        List<Aluno> listaInativos = this.alunoRepository.findByStatusInativo();
        Assert.assertTrue(listaInativos.stream().anyMatch(a -> a.getNome().equals("Julia Inativa Repo")));
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Beatriz Oliveira");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ENFERMAGEM);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("700004");
        this.alunoRepository.save(aluno);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("BEATRIZ");
        Assert.assertFalse(resultado.isEmpty());
        Assert.assertEquals("Beatriz Oliveira", resultado.get(0).getNome());
    }

    @Test
    public void salvarEBuscarPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Santos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("700005");
        Aluno salvo = this.alunoRepository.save(aluno);

        Aluno encontrado = this.alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("700005", encontrado.getMatricula());
    }
}