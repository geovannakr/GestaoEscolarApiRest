package com.example.gestaoEscolar.controller;

import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRequisicaoDTO;
import com.example.gestaoEscolar.dto.professor.CriacaoProfessorRespostaDTO;
import com.example.gestaoEscolar.service.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController(ProfessorService service){ this.service = service; }

    @PostMapping
    public ResponseEntity<CriacaoProfessorRespostaDTO> criarProfessor(@Valid @RequestBody CriacaoProfessorRequisicaoDTO requisicaoProfessor){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(requisicaoProfessor));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CriacaoProfessorRespostaDTO>> buscarTodosProfessores(){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarProfessores());
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriacaoProfessorRespostaDTO> buscarProfessorPorId(@PathVariable int id){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarPorId(id));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriacaoProfessorRespostaDTO> atualizarProfessor(@Valid @PathVariable int id, @RequestBody CriacaoProfessorRequisicaoDTO requisicaoProfessor){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.atualizarProfessor(id, requisicaoProfessor));
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProfessor(@PathVariable int id){
        try{
            service.deletarProfessor(id);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
