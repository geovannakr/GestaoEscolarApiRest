package com.example.gestaoEscolar.controller;

import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRequisicaoDTO;
import com.example.gestaoEscolar.dto.aluno.CriacaoAlunoRespostaDTO;
import com.example.gestaoEscolar.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<CriacaoAlunoRespostaDTO> criarAluno(@Valid @RequestBody CriacaoAlunoRequisicaoDTO requisicaoAluno){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(requisicaoAluno));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CriacaoAlunoRespostaDTO>> buscarTodosAlunos(){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarAlunos());
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriacaoAlunoRespostaDTO> buscarAlunoPorId(@PathVariable int id){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarPorId(id));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriacaoAlunoRespostaDTO> atualizarAluno(@Valid @PathVariable int id, @RequestBody CriacaoAlunoRequisicaoDTO requisicaoAluno){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.atualizarAluno(id, requisicaoAluno));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAluno(@PathVariable int id){
        try{
            service.deletarAluno(id);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
