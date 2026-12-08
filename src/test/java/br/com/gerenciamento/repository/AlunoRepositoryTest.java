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
        ativo.setNome("Lucas Almeida");
        ativo.setCurso(Curso.INFORMATICA);
        ativo.setTurno(Turno.MATUTINO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("202610");
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Marcos Paulo");
        inativo.setCurso(Curso.DIREITO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("202611");
        this.alunoRepository.save(inativo);

        List<Aluno> resultado = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(Status.ATIVO, resultado.get(0).getStatus());
        Assert.assertEquals("Lucas Almeida", resultado.get(0).getNome());
    }

    @Test
    public void findByStatusInativo() {
        Aluno ativo = new Aluno();
        ativo.setNome("Camila Nunes");
        ativo.setCurso(Curso.ENFERMAGEM);
        ativo.setTurno(Turno.MATUTINO);
        ativo.setStatus(Status.ATIVO);
        ativo.setMatricula("202612");
        this.alunoRepository.save(ativo);

        Aluno inativo = new Aluno();
        inativo.setNome("Bruno Costa");
        inativo.setCurso(Curso.ADMINISTRACAO);
        inativo.setTurno(Turno.NOTURNO);
        inativo.setStatus(Status.INATIVO);
        inativo.setMatricula("202613");
        this.alunoRepository.save(inativo);

        List<Aluno> resultado = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals(Status.INATIVO, resultado.get(0).getStatus());
        Assert.assertEquals("Bruno Costa", resultado.get(0).getNome());
    }

    @Test
    public void findByNomeContainingIgnoreCase() {
        Aluno aluna1 = new Aluno();
        aluna1.setNome("Fernanda Costa");
        aluna1.setCurso(Curso.BIOMEDICINA);
        aluna1.setTurno(Turno.MATUTINO);
        aluna1.setStatus(Status.ATIVO);
        aluna1.setMatricula("202614");
        this.alunoRepository.save(aluna1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Roberto Lima");
        aluno2.setCurso(Curso.CONTABILIDADE);
        aluno2.setTurno(Turno.NOTURNO);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("202615");
        this.alunoRepository.save(aluno2);

        List<Aluno> encontrados = this.alunoRepository.findByNomeContainingIgnoreCase("FERNANDA");
        Assert.assertEquals(1, encontrados.size());
        Assert.assertEquals("Fernanda Costa", encontrados.get(0).getNome());
    }

    @Test
    public void salvarEAtualizarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Patricia Gomes");
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("202616");
        Aluno salvo = this.alunoRepository.save(aluno);

        salvo.setCurso(Curso.DIREITO);
        salvo.setStatus(Status.INATIVO);
        this.alunoRepository.save(salvo);

        Aluno atualizado = this.alunoRepository.findById(salvo.getId()).orElse(null);
        Assert.assertNotNull(atualizado);
        Assert.assertEquals(Curso.DIREITO, atualizado.getCurso());
        Assert.assertEquals(Status.INATIVO, atualizado.getStatus());
    }
}
