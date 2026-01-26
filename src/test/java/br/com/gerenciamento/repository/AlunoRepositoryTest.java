package br.com.gerenciamento.repository;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;

import java.util.List;

import org.junit.Assert;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository; 

    @Test
    public void salvarAlunoComSucesso(){
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        
        Aluno salvo = alunoRepository.save(aluno);
        Assert.assertNotNull(salvo.getId()); 
    }

    @Test
    public void findByStatusAtivoRetornaApenasAtivos(){
        Aluno alunoAtivo = new Aluno(); 
        alunoAtivo.setId(2L); 
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.CONTABILIDADE);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setNome("Reinan"); 
        alunoAtivo.setMatricula("131313");
        
        this.alunoRepository.save(alunoAtivo);
        
        Aluno alunoInativo = new Aluno(); 
        alunoInativo.setId(3L); 
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setNome("Sandra"); 
        alunoInativo.setMatricula("151513");
        
        this.alunoRepository.save(alunoInativo);

        List<Aluno> ativos =alunoRepository.findByStatusAtivo(); 

        Assert.assertFalse(ativos.isEmpty());
        for(Aluno a : ativos){
            Assert.assertEquals(Status.ATIVO, a.getStatus());
        }
    }

    @Test
    public void findByStatusAtivoRetornaApenasInativos(){
        Aluno alunoAtivo = new Aluno(); 
        alunoAtivo.setId(2L); 
        alunoAtivo.setTurno(Turno.NOTURNO);
        alunoAtivo.setCurso(Curso.CONTABILIDADE);
        alunoAtivo.setStatus(Status.ATIVO);
        alunoAtivo.setNome("Reinan"); 
        alunoAtivo.setMatricula("131313");
        
        this.alunoRepository.save(alunoAtivo);
        
        Aluno alunoInativo = new Aluno(); 
        alunoInativo.setId(3L); 
        alunoInativo.setTurno(Turno.NOTURNO);
        alunoInativo.setCurso(Curso.CONTABILIDADE);
        alunoInativo.setStatus(Status.INATIVO);
        alunoInativo.setNome("Sandra"); 
        alunoInativo.setMatricula("151513");
        
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativo =alunoRepository.findByStatusInativo(); 

        Assert.assertFalse(inativo.isEmpty());
        for(Aluno a : inativo){
            Assert.assertEquals(Status.INATIVO, a.getStatus());
        }
    }

    @Test
    public void findByNomeContainingIngnoreCaseRetornaCorretamente(){
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius Silva");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        
        this.alunoRepository.save(aluno); 
        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("Vinicius"); 
        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("Vinicius Silva", resultado.get(0).getNome());
    }
}
