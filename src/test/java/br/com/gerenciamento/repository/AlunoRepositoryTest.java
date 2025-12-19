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
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    // --- TESTE 1: Salvar e Buscar ---
    @Test
    public void testSalvar() {
        Aluno aluno = new Aluno();
        aluno.setNome("Estudante Teste"); 
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO); 
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("112233");
        
        this.alunoRepository.save(aluno);
        
        Aluno alunoSalvo = this.alunoRepository.findById(aluno.getId()).orElse(null);
        Assert.assertNotNull(alunoSalvo);
        Assert.assertEquals("Estudante Teste", alunoSalvo.getNome());
    }

    // --- TESTE 2: Buscar por Status Ativo ---
    @Test
    public void testFindByStatusAtivo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Ativo Silva");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO); 
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("223344");
        this.alunoRepository.save(aluno);

        List<Aluno> listaAtivos = this.alunoRepository.findByStatusAtivo();
                
        Assert.assertTrue(!listaAtivos.isEmpty());
    }

    // --- TESTE 3: Buscar por Status Inativo ---
    @Test
    public void testFindByStatusInativo() {
        Aluno aluno = new Aluno();
        aluno.setNome("Aluno Inativo Santos");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("334455");
        this.alunoRepository.save(aluno);

        List<Aluno> listaInativos = this.alunoRepository.findByStatusInativo();
        
        Assert.assertTrue(!listaInativos.isEmpty());
    }

    // --- TESTE 4: Buscar por Nome (IgnoreCase) ---
    @Test
    public void testFindByNomeContainingIgnoreCase() {
        Aluno aluno = new Aluno();
        aluno.setNome("Roberto Carlos");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("445566");
        this.alunoRepository.save(aluno);

        List<Aluno> lista = this.alunoRepository.findByNomeContainingIgnoreCase("roberto");
        
        Assert.assertTrue(!lista.isEmpty());
        Assert.assertTrue(lista.get(0).getNome().contains("Roberto"));
    }
}