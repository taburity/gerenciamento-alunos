package br.com.gerenciamento.controller;

import br.com.gerenciamento.enums.*;
import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.ModelAndView;
import java.util.List;

@SpringBootTest
public class AlunoControllerTest {
    @Autowired
    private AlunoController alunoController;

    @Autowired
    private ServiceAluno serviceAluno;

    private Aluno criarAlunoExemplo(String nome) {
        Aluno aluno = new Aluno();
        aluno.setNome(nome);
        aluno.setMatricula("123" + nome.hashCode());
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setTurno(Turno.MATUTINO);
        aluno.setStatus(Status.ATIVO);
        return aluno;
    }

    @Test
    public void abrirTelaInserirAlunos() {
        ModelAndView mv = alunoController.insertAlunos();
        Assertions.assertEquals("Aluno/formAluno", mv.getViewName());
        Assertions.assertNotNull(mv.getModel().get("aluno"));
    }

    @Test
    public void inserirAlunoComSucesso() throws Exception {
        Aluno aluno = criarAlunoExemplo("Carlos Silva");
        BindingResult bindingResult = new BeanPropertyBindingResult(aluno, "aluno");
        ModelAndView mv = alunoController.inserirAluno(aluno, bindingResult);
        Assertions.assertEquals("redirect:/alunos-adicionados", mv.getViewName());

        //verifica se foi persistido
        List<Aluno> todos = serviceAluno.findAll();
        Assertions.assertTrue(todos.stream().anyMatch(a -> "Carlos Silva".equals(a.getNome())));
    }

    @Test
    public void listarAlunosAtivos() {
        Aluno alunoAtivo = criarAlunoExemplo("Ana Lima");
        serviceAluno.save(alunoAtivo);

        ModelAndView mv = alunoController.listaAlunosAtivos();
        List<Aluno> ativos = (List<Aluno>) mv.getModel().get("alunosAtivos");
        Assertions.assertTrue(ativos.stream().anyMatch(a -> "Ana Lima".equals(a.getNome())));
        Assertions.assertEquals("Aluno/alunos-ativos", mv.getViewName());
    }

    @Test
    public void pesquisarAlunoPorNome() {
        Aluno aluno = criarAlunoExemplo("Bruno Costa");
        serviceAluno.save(aluno);

        ModelAndView mv = alunoController.pesquisarAluno("Bruno");
        List<Aluno> resultado = (List<Aluno>) mv.getModel().get("ListaDeAlunos");

        Assertions.assertFalse(resultado.isEmpty());
        Assertions.assertTrue(resultado.stream().anyMatch(a -> "Bruno Costa".equals(a.getNome())));
        Assertions.assertEquals("Aluno/pesquisa-resultado", mv.getViewName());
    }
}
