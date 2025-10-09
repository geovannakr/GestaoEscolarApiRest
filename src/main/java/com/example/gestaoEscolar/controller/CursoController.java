package com.example.gestaoEscolar.controller;

import com.example.gestaoEscolar.dto.curso.CriacaoCursoRequisicaoDTO;
import com.example.gestaoEscolar.dto.curso.CriacaoCursoRespostaDTO;
import com.example.gestaoEscolar.service.AlunoService;
import com.example.gestaoEscolar.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/curso")
public class CursoController {
    private final CursoService service;

    public CursoController(CursoService service){ this.service = service;}

    @PostMapping
    public ResponseEntity<CriacaoCursoRespostaDTO> criarCurso(@Valid @RequestBody CriacaoCursoRequisicaoDTO requisicaoCurso){
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(requisicaoCurso));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CriacaoCursoRespostaDTO>> buscarTodosCursos(){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarCursos());
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriacaoCursoRespostaDTO> buscarCursoPorId(@PathVariable int id){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarPorId(id));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriacaoCursoRespostaDTO> atualizarCurso(@Valid @PathVariable int id, @RequestBody CriacaoCursoRequisicaoDTO requisicaoCurso){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.atualizarCurso(id, requisicaoCurso));
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCurso(@PathVariable int id){
        try{
            service.deletarCurso(id);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
