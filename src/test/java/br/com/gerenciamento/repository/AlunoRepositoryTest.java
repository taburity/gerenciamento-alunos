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

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Before
    public void limparBanco() {
        this.alunoRepository.deleteAll();
    }

    @Test
    public void findByStatusAtivo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Joao Pedro");
        ativo.setMatricula("MAT101");
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setStatus(Status.ATIVO);
        ativo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Maria Clara");
        inativo.setMatricula("MAT102");
        inativo.setCurso(Curso.DIREITO);
        inativo.setStatus(Status.INATIVO);
        inativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(inativo);

        List<Aluno> ativos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, ativos.size());
        Assert.assertEquals("Joao Pedro", ativos.get(0).getNome());
        Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
    }

    @Test
    public void findByStatusInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Rafael Souza");
        ativo.setMatricula("MAT103");
        ativo.setCurso(Curso.BIOMEDICINA);
        ativo.setStatus(Status.ATIVO);
        ativo.setTurno(Turno.MATUTINO);
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Beatriz Lima");
        inativo.setMatricula("MAT104");
        inativo.setCurso(Curso.ENFERMAGEM);
        inativo.setStatus(Status.INATIVO);
        inativo.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(inativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, inativos.size());
        Assert.assertEquals("Beatriz Lima", inativos.get(0).getNome());
        Assert.assertEquals(Status.INATIVO, inativos.get(0).getStatus());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Gabriel Henrique");
        aluno.setMatricula("MAT105");
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.NOTURNO);
        this.alunoRepository.save(aluno);

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("HENRIQUE");
        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Gabriel Henrique", encontrados.get(0).getNome());
    }

    @Test
    public void atualizarAlunoNoRepositorio() {
        Aluno aluno = new Aluno();
        aluno.setNome("Pedro Augusto");
        aluno.setMatricula("MAT106");
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setTurno(Turno.MATUTINO);
        Aluno salvo = this.alunoRepository.save(aluno);

        salvo.setStatus(Status.INATIVO);
        this.alunoRepository.save(salvo);

        Aluno atualizado = this.alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(atualizado);
        Assert.assertEquals(Status.INATIVO, atualizado.getStatus());
    }
}