package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import java.util.List;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test
    public void contextLoads() {
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Ativo");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("111222");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Carla Inativa");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("333444");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> lista = this.alunoRepository.findByStatusAtivo();
        Assert.assertTrue(lista.size() >= 1);
        for (Aluno a : lista) {
            Assert.assertEquals(Status.ATIVO, a.getStatus());
        }
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Rafael Inativo");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.ENFERMAGEM);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("555666");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> lista = this.alunoRepository.findByStatusInativo();
        Assert.assertTrue(lista.size() >= 1);
        for (Aluno a : lista) {
            Assert.assertEquals(Status.INATIVO, a.getStatus());
        }
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("777888");
        this.alunoRepository.save(aluno);

        List<Aluno> lista = this.alunoRepository.findByNomeContainingIgnoreCase("gabriel");
        Assert.assertFalse(lista.isEmpty());
    }

    @Test
    public void salvarEBuscarPorId() {
        Aluno aluno = new Aluno();
        aluno.setNome("Izadora");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("999000");
        this.alunoRepository.save(aluno);

        Aluno encontrado = this.alunoRepository.findById(aluno.getId()).orElse(null);
        Assert.assertNotNull(encontrado);
        Assert.assertEquals("Izadora", encontrado.getNome());
    }
}
