package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    public Aluno CriarAluno(Long id, String nome, Curso curso,Turno turno, Status status, String matricula){
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setCurso(curso);
        aluno.setTurno(turno);
        aluno.setStatus(status);
        aluno.setMatricula(matricula);
        aluno.setId(id);

        return aluno;
    }

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test(expected = NoSuchElementException.class)
    public void testDeleteById(){
        this.serviceAluno.save(CriarAluno(1L,"Vinicius",Curso.ENFERMAGEM ,Turno.NOTURNO, Status.ATIVO, "123456"));

        this.serviceAluno.deleteById(1L);
        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertNull(alunoRetorno);
    }

    @Test
    public void testFindAll(){
        List<Aluno> alunos;
        this.serviceAluno.save(CriarAluno(1L,"Vinicius",Curso.ENFERMAGEM ,Turno.NOTURNO, Status.ATIVO, "123456"));
        this.serviceAluno.save(CriarAluno(1L,"Dalinar",Curso.ADMINISTRACAO ,Turno.NOTURNO, Status.ATIVO, "123456"));

        alunos = serviceAluno.findAll();
        Assert.assertNotNull(alunos);
        Assert.assertEquals(2,alunos.size());
    }

    @Test
    public void testFindByStatusInativo(){
        List<Aluno> alunos;

        this.serviceAluno.save(CriarAluno(1L,"Vinicius",Curso.ENFERMAGEM ,Turno.NOTURNO, Status.ATIVO, "123456"));
        this.serviceAluno.save(CriarAluno(1L,"Dalinar",Curso.ADMINISTRACAO ,Turno.NOTURNO, Status.INATIVO, "123456"));

        alunos = serviceAluno.findByStatusInativo();
        Assert.assertEquals(1, alunos.size());
    }

    @Test
    public void testFindByNomeContainingIgnoreCase(){
        List<Aluno> alunos;

        this.serviceAluno.save(CriarAluno(1L,"ADOLIN KOLIN",Curso.DIREITO ,Turno.NOTURNO, Status.ATIVO, "123456"));
        this.serviceAluno.save(CriarAluno(2L,"Dalinar Kolin",Curso.ADMINISTRACAO ,Turno.NOTURNO, Status.INATIVO, "335679"));
        this.serviceAluno.save(CriarAluno(3L,"Kaladin Stormblessed",Curso.ENFERMAGEM ,Turno.NOTURNO, Status.ATIVO, "588920"));

        alunos = serviceAluno.findByNomeContainingIgnoreCase("kolin");
        Assert.assertEquals(2, alunos.size());
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }
}