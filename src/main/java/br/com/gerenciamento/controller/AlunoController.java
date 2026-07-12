package br.com.gerenciamento.controller;

import br.com.gerenciamento.model.Aluno;
import br.com.gerenciamento.service.ServiceAluno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AlunoController {

    @Autowired
    private ServiceAluno serviceAluno;

    @GetMapping("/alunos-cadastrados")
    public ModelAndView alunosCadastrados() {
        ModelAndView mv = new ModelAndView("Aluno/alunosCadastrados");
        mv.addObject("alunosList", serviceAluno.findAll());
        return mv;
    }

    @GetMapping("/inserirAlunos")
    public ModelAndView inserirAlunos() {
        ModelAndView mv = new ModelAndView("Aluno/formAluno");
        mv.addObject("aluno", new Aluno());
        return mv;
    }

    @PostMapping("/InsertAlunos")
    public String insertAlunos(Aluno aluno) {
        serviceAluno.save(aluno);
        return "redirect:/alunos-cadastrados";
    }
}