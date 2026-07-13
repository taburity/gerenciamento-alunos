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
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
@Transactional
@TestPropertySource(properties = "spring.datasource.url=jdbc:hsqldb:mem:alunorepositorytest")
public class AlunoRepositoryTest {

    @Autowired
    private AlunoRepository alunoRepository;

    private Aluno criarAluno(String nome, String matricula, Status status){
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula(matricula);
        aluno.setCurso(Curso.INFORMATICA);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setStatus(status);
        return aluno;
    }

    @Test
    public void findByStatusInativo(){
        Aluno alunoAtivo = criarAluno("PedroAtivo", "MAT001", Status.ATIVO);
        Aluno alunoInativo = criarAluno("LucasInativo", "MAT002", Status.INATIVO);
        this.alunoRepository.save(alunoAtivo);
        this.alunoRepository.save(alunoInativo);

        List<Aluno> inativos = this.alunoRepository.findByStatusInativo();

        Assert.assertTrue(inativos.stream().anyMatch(a -> a.getNome().equals("LucasInativo")));
        Assert.assertTrue(inativos.stream().noneMatch(a ->a.getNome().equals("PedroAtivo")));
    }

    @Test
    public void deveEncontrarAlunoComStatusAtivo() {
        Aluno alunoAtivo = criarAluno("MariaAtiva", "MAT003", Status.ATIVO);
        Aluno alunoInativo = criarAluno("JoaoInativo", "MAT004", Status.INATIVO);

        alunoRepository.save(alunoAtivo);
        alunoRepository.save(alunoInativo);

        List<Aluno> resultado = alunoRepository.findByStatusAtivo();

        Assert.assertTrue(resultado.stream()
                .anyMatch(a -> a.getNome().equals("MariaAtiva")));

        Assert.assertFalse(resultado.stream()
                .anyMatch(a -> a.getNome().equals("JoaoInativo")));
    }

    @Test
    public void devePesquisarAlunoPorParteDoNome() {
        Aluno aluno = criarAluno("FernandaTeste", "MAT005", Status.ATIVO);
        alunoRepository.save(aluno);

        List<Aluno> resultado = alunoRepository.findByNomeContainingIgnoreCase("fernanda");

        Assert.assertEquals(1, resultado.size());
        Assert.assertEquals("FernandaTeste", resultado.get(0).getNome());
    }

    @Test
    public void deveSalvarAlunoEConsultarPeloId() {
        Aluno aluno = criarAluno("AlunoConsultaId", "MAT006", Status.ATIVO);

        Aluno salvo = alunoRepository.save(aluno);

        Aluno encontrado = alunoRepository.findById(salvo.getId()).orElse(null);

        Assert.assertNotNull(encontrado);
        Assert.assertEquals("AlunoConsultaId", encontrado.getNome());
    }
}