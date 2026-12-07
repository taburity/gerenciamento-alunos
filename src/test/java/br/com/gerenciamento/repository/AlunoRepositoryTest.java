package br.com.gerenciamento.repository;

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

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    AlunoRepository alunoRepository;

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

    @Test(expected = ConstraintViolationException.class)
    public void testSaveNomeInvalido() {
        this.alunoRepository.save(CriarAluno(1L,"Sly",Curso.BIOMEDICINA ,Turno.MATUTINO, Status.ATIVO, "123456"));
    }

    @Test
    public void testBuscarNomeInvalido(){
        List<Aluno> alunos;
        alunos = alunoRepository.findByNomeContainingIgnoreCase("Renarim");

        Assert.assertEquals(0, alunos.size());
    }

    @Test
    public void testFindByIdAtivo(){
        List<Aluno> alunos;
        this.alunoRepository.save(CriarAluno(1L,"ADOLIN KOLIN",Curso.DIREITO ,Turno.NOTURNO, Status.ATIVO, "123456"));
        this.alunoRepository.save(CriarAluno(2L,"Dalinar Kolin",Curso.ADMINISTRACAO ,Turno.NOTURNO, Status.INATIVO, "335679"));

        alunos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals("ADOLIN KOLIN", alunos.get(0).getNome());
        Assert.assertEquals(1, alunos.size());
    }

    @Test
    public void testFindByIdAtivoFalha(){
        List<Aluno> alunos;
        this.alunoRepository.save(CriarAluno(1L,"ADOLIN KOLIN",Curso.DIREITO ,Turno.NOTURNO, Status.INATIVO, "123456"));

        alunos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(0, alunos.size());
    }


}
