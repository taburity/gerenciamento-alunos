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
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit4.SpringRunner;
import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    @Test 
    public void findByStatusAtivo(){
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Erik Nascimento");
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.INFORMATICA);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("0001");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Evelyn Julia");
        alunoInativo.setTurno(Turno.MATUTINO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("0002");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosAtivos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(1, alunosAtivos.size());
        Assert.assertEquals(Status.ATIVO, alunosAtivos.get(0).getStatus());
        Assert.assertEquals("Erik Nascimento", alunosAtivos.get(0).getNome());
    }

    @Test 
    public void findByStatusInativo(){
        Aluno alunoAtivo = new Aluno();
        alunoAtivo.setNome("Celio Paulino");
        alunoAtivo.setTurno(Turno.MATUTINO);
        alunoAtivo.setCurso(Curso.ADMINISTRACAO);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setMatricula("0003");
        this.alunoRepository.save(alunoAtivo);

        Aluno alunoInativo = new Aluno();
        alunoInativo.setNome("Solange Mariano");
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.BIOMEDICINA);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setMatricula("0004");
        this.alunoRepository.save(alunoInativo);

        List<Aluno> alunosInativos = this.alunoRepository.findByStatusInativo();
        Assert.assertEquals(1, alunosInativos.size());
        Assert.assertEquals(Status.INATIVO, alunosInativos.get(0).getStatus());
        Assert.assertEquals("Solange Mariano", alunosInativos.get(0).getNome());
    }

    @Test 
    public void findByNomeContainingIgnoreCase(){
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Jorge Luis");
        aluno1.setTurno(Turno.NOTURNO);
        aluno1.setCurso(Curso.DIREITO);
        aluno1.setStatus(Status.ATIVO);
        aluno1.setMatricula("0005");
        this.alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Livia Maria");
        aluno2.setTurno(Turno.MATUTINO);
        aluno2.setCurso(Curso.ENFERMAGEM);
        aluno2.setStatus(Status.ATIVO);
        aluno2.setMatricula("0006");
        this.alunoRepository.save(aluno2);

        List<Aluno> resultado = this.alunoRepository.findByNomeContainingIgnoreCase("LUIS");
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Jorge Luis", resultado.get(0).getNome());
    }

    @Test 
    public void salvarEBuscarAlunoPorId(){
        Aluno aluno = new Aluno();
        aluno.setNome("Sergio Oliveira");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("0007");
        Aluno alunoSalvo = this.alunoRepository.save(aluno);

        Optional<Aluno> encontrado = this.alunoRepository.findById(alunoSalvo.getId());
        Assert.assertTrue(encontrado.isPresent());
        Assert.assertEquals("Sergio Oliveira", encontrado.get().getNome());
    }


}
