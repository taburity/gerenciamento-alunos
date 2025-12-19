package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    // --- TESTE 1: Salvar Aluno ---
    @Test
    public void salvarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Antonio");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO); 
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        
        this.serviceAluno.save(aluno);
        
        Assert.assertNotNull(aluno.getId());
    }

    // --- TESTE 2: Alterar Aluno ---
    @Test
    public void alterarAluno() {
        Aluno aluno = new Aluno();
        aluno.setNome("Maria");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("654321");
        this.serviceAluno.save(aluno);
        
        // Altera o nome
        aluno.setNome("Maria Silva");
        this.serviceAluno.save(aluno);
        
        // Busca novamente para conferir
        Aluno alunoAlterado = this.serviceAluno.getById(aluno.getId());
        Assert.assertEquals("Maria Silva", alunoAlterado.getNome());
    }

    // --- TESTE 3: Buscar Aluno por ID ---
    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(aluno.getId());
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    // --- TESTE 4: Tentar salvar sem nome (Validação) ---
    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }
    
    // --- TESTE 5: Excluir Aluno ---
    @Test
    public void excluirAluno() {
        Aluno aluno = new Aluno();
        
        aluno.setNome("Carlos Silva"); 
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.DIREITO); 
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("987654");
        this.serviceAluno.save(aluno);
        
        Long id = aluno.getId();
        this.serviceAluno.deleteById(id);
        
        // Verifica se foi excluído
        Assert.assertThrows(Exception.class, () -> {
            this.serviceAluno.getById(id);
        });
    }
}