package com.example.gestaoEscolar.controller;

import com.example.gestaoEscolar.dto.turma.CriacaoTurmaRequisicaoDTO;
import com.example.gestaoEscolar.dto.turma.CriacaoTurmaRespostaDTO;
import com.example.gestaoEscolar.service.TurmaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/turma")
public class TurmaController {

    private final TurmaService service;

    public TurmaController(TurmaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CriacaoTurmaRespostaDTO> criarAluno (@Valid @RequestBody CriacaoTurmaRequisicaoDTO requisicaoTurma) {
        try{
            return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(requisicaoTurma));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CriacaoTurmaRespostaDTO>> buscarTodasTurmas(){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.listarTurmas());
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriacaoTurmaRespostaDTO> buscarTurmaPorId(@PathVariable int id){
        try {
            return ResponseEntity.status(HttpStatus.OK).body(service.listarPorId(id));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriacaoTurmaRespostaDTO> atualizarTurma(@Valid @PathVariable int id, @RequestBody CriacaoTurmaRequisicaoDTO requisicaoTurma){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(service.atualizarTurma(id, requisicaoTurma));
        }catch (SQLException e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTurma(@PathVariable int id){
        try{
            service.deletarTurma(id);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
