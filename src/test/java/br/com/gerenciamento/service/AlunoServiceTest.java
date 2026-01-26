package br.com.gerenciamento.service;

import java.util.List; 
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

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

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

    @Test
    public void salvarAluno(){
        Aluno aluno = new Aluno(); 
        aluno.setId(2L); 
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setNome("Henrique"); 
        aluno.setMatricula("121212");
        this.serviceAluno.save(aluno);
        Assert.assertNotNull(aluno.getId()); 
    }

    @Test
    public void findAllRetornaLista(){
        Aluno aluno = new Aluno(); 
        aluno.setId(3L); 
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.CONTABILIDADE);
        aluno.setStatus(Status.ATIVO);
        aluno.setNome("Reinan"); 
        aluno.setMatricula("131313");
        this.serviceAluno.save(aluno);
        Assert.assertFalse(serviceAluno.findAll().isEmpty()); 
    }

    @Test
public void findByStatusAtivoRetornaAlunoComDadosCorretos(){
    Aluno aluno = new Aluno(); 
    aluno.setId(4L); 
    aluno.setTurno(Turno.NOTURNO);
    aluno.setCurso(Curso.CONTABILIDADE);
    aluno.setStatus(Status.ATIVO);
    aluno.setNome("Bárbara"); 
    aluno.setMatricula("141414");

    this.serviceAluno.save(aluno);

    List<Aluno> ativos = serviceAluno.findByStatusAtivo();

    Assert.assertEquals(1, ativos.size());
    Assert.assertEquals("Bárbara", ativos.get(0).getNome());
    Assert.assertEquals("141414", ativos.get(0).getMatricula());
    Assert.assertEquals(Status.ATIVO, ativos.get(0).getStatus());
}


    @Test
    public void findByStatusAtivoNaoRetornaNulo(){
        List<Aluno> ativos = serviceAluno.findByStatusAtivo(); 
        Assert.assertNotNull(ativos); 
    }
}