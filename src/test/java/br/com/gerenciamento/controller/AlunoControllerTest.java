package br.com.gerenciamento.controller;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.servlet.ModelAndView;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoControllerTest {

    @Autowired
    private AlunoController alunoController;

    @Test
    public void pesquisarAlunoComNomeVazio() throws Exception {
        ModelAndView modelAndView = this.alunoController.pesquisarAluno("");
        
        Assert.assertNotNull(modelAndView.getModel().get("ListaDeAlunos"));
    }

    @Test
    public void testListagemAlunos() {
        ModelAndView modelAndView = this.alunoController.listagemAlunos();
        
        Assert.assertNotNull(modelAndView.getModel().get("alunosList"));
    }

    @Test
    public void testListaAlunosAtivos() {
        ModelAndView modelAndView = this.alunoController.listaAlunosAtivos();
  
        Assert.assertNotNull(modelAndView.getModel().get("alunosAtivos"));
    }

    @Test
    public void testInsertAlunos() {
        ModelAndView modelAndView = this.alunoController.insertAlunos();
        
        Assert.assertNotNull(modelAndView.getModel().get("aluno"));
    }
}
