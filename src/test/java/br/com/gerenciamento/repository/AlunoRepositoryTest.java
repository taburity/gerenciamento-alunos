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
    public void limparBase() {
        this.alunoRepository.deleteAll();
    }

    @Test
    public void findByStatusAtivo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Lucas Almeida");
        alunoAtivo.setMatricula("MAT1001");
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Beatriz Souza");
        alunoInativo.setMatricula("MAT1002");
        alunoInativo.setCurso(Curso.ADMINISTRACAO);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);

        this.alunoRepository.save(alunoAtivo);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals("Lucas Almeida", ativos.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
    }

    @Test
    public void findByStatusInativo() {
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Marcos Vinicius");
        alunoAtivo.setMatricula("MAT2001");
        alunoAtivo.setCurso(Curso.DIREITO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setTurno(Turno.MATUTINO);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Camila Rocha");
        alunoInativo.setMatricula("MAT2002");
        alunoInativo.setCurso(Curso.ENFERMAGEM);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setTurno(Turno.NOTURNO);

        this.alunoRepository.save(alunoAtivo);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals("Camila Rocha", inativos.get(0).getNome());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Gabriel Santos");
        aluno1.setMatricula("MAT3001");
        aluno1.setCurso(Curso.INFORMATICA);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setTurno(Turno.NOTURNO);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Juliana Costa");
        aluno2.setMatricula("MAT3002");
        aluno2.setCurso(Curso.CONTABILIDADE);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setTurno(Turno.MATUTINO);

        this.alunoRepository.save(aluno1);
        this.alunoRepository.save(aluno2);

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("gabriel");
        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Gabriel Santos", encontrados.get(0).getNome());

        List<Aluno> nenhum = this.alunoRepository.findByNomeContainingIgnoreCase("inexistente");
        Assert.assertTrue(nenhum.isEmpty());
    }

    @Test
    public void atualizarAlunoExistente() {
        Aluno aluno = new Aluno();
        aluno.setNome("Rafael Lima");
        aluno.setMatricula("MAT4001");
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);

        Aluno salvo = this.alunoRepository.save(aluno);
        salvo.setNome("Rafael Lima Junior");
        salvo.setStatus(Status.INATIVO);
        salvo.setCurso(Curso.DIREITO);
        this.alunoRepository.save(salvo);

        Optional<Aluno> atualizado = this.alunoRepository.findById(salvo.getId());
        Assert.assertTrue(atualizado.isPresent());
        Assert.assertEquals("Rafael Lima Junior", atualizado.get().getNome());
        Assert.assertEquals(Status.INATIVO, atualizado.get().getStatus());
        Assert.assertEquals(Curso.DIREITO, atualizado.get().getCurso());
    }
}

