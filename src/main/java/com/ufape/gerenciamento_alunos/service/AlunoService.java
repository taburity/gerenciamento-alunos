package com.ufape.gerenciamento_alunos.service;

import com.ufape.gerenciamento_alunos.model.Aluno;
import com.ufape.gerenciamento_alunos.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {
    
    @Autowired
    private AlunoRepository alunoRepository;
    
    public Aluno salvarAluno(Aluno aluno) {
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do aluno não pode ser vazio");
        }
        if (aluno.getMatricula() == null || aluno.getMatricula().trim().isEmpty()) {
            throw new IllegalArgumentException("Matrícula não pode ser vazia");
        }
        if (alunoRepository.existsByMatricula(aluno.getMatricula())) {
            throw new IllegalArgumentException("Matrícula já cadastrada");
        }
        return alunoRepository.save(aluno);
    }
    
    public List<Aluno> listarTodos() {
        return alunoRepository.findAll();
    }
    
    public Optional<Aluno> buscarPorId(Long id) {
        return alunoRepository.findById(id);
    }
    
    public Optional<Aluno> buscarPorMatricula(String matricula) {
        return alunoRepository.findByMatricula(matricula);
    }
    
    public void deletarAluno(Long id) {
        if (!alunoRepository.existsById(id)) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }
        alunoRepository.deleteById(id);
    }
    
    public Aluno atualizarAluno(Long id, Aluno alunoAtualizado) {
        Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Aluno não encontrado"));
        
        aluno.setNome(alunoAtualizado.getNome());
        aluno.setEmail(alunoAtualizado.getEmail());
        aluno.setCurso(alunoAtualizado.getCurso());
        
        return alunoRepository.save(aluno);
    }
}