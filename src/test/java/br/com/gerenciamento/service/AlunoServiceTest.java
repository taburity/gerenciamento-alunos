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

    private Aluno criarAlunoPadrao(){
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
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
    public void deleteById(){
        Aluno aluno = criarAlunoPadrao();
        this.serviceAluno.save(aluno);
        this.serviceAluno.deleteById(aluno.getId());
        Assert.assertThrows(NoSuchElementException.class, () -> {
            this.serviceAluno.getById(aluno.getId());
        });
    }

    @Test
    public void findAll(){
        Aluno aluno = criarAlunoPadrao();
        Aluno aluno2 = criarAlunoPadrao();
        int quantidadeAntes = this.serviceAluno.findAll().size();
        this.serviceAluno.save(aluno);
        this.serviceAluno.save(aluno2);
        List<Aluno> alunos = this.serviceAluno.findAll();
        Assert.assertEquals(alunos.size(),quantidadeAntes+2);
        Assert.assertEquals(alunos.get(quantidadeAntes).getId(), aluno.getId());
        Assert.assertEquals(alunos.get(quantidadeAntes+1).getId(), aluno2.getId());
    }

    @Test
    public void findByStatusAtivo(){
        Aluno aluno = criarAlunoPadrao();
        this.serviceAluno.save(aluno);
        List<Aluno> alunosAtivos = this.serviceAluno.findByStatusAtivo();
        boolean flag = false;
        for(Aluno a : alunosAtivos){
            if (a.getId().equals(aluno.getId())){
                flag = true;
                break;
            }
        }
        Assert.assertTrue(flag);
    }

    @Test
    public void findByNomeContainingIgnoreCase(){
        Aluno aluno = criarAlunoPadrao();
        String nomeUper = aluno.getNome().toUpperCase();
        this.serviceAluno.save(aluno);
        List<Aluno> alunosEncontrados = this.serviceAluno.findByNomeContainingIgnoreCase(nomeUper);
        boolean flag = false;
        for(Aluno a : alunosEncontrados){
            if (a.getId().equals(aluno.getId())){
                flag = true;
                break;
            }
        }
        Assert.assertTrue(flag);
    }
}

