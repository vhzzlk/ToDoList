package com.ToDo.list.controller;

import com.ToDo.list.dto.TarefaDTO;
import com.ToDo.list.dto.UsuarioDTO;
import com.ToDo.list.service.TarefaService;
import com.ToDo.list.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {


    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criar(@Valid @RequestBody TarefaDTO dto) {
        tarefaService.criarTarefa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Tarefa criado com sucesso");
    }

    @PostMapping("/criar1")
    public ResponseEntity<?> criar1(@Valid @RequestBody TarefaDTO dto) {
        tarefaService.criarTarefa1(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Tarefa criado com sucesso");
    }

    @GetMapping("/listar")
   public ResponseEntity <?> listar(){
       return ResponseEntity.ok(tarefaService.listarTarefas());
   }

   @GetMapping("/{Id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long Id){
        return ResponseEntity.ok(tarefaService.buscarTarefaPorId(Id));
   }

   @PutMapping("/{Id}")
    public ResponseEntity<?> atualizar(@PathVariable Long Id,@Valid @RequestBody TarefaDTO dto){
       tarefaService.atualizarTarefa(Id,dto);
       return ResponseEntity.ok("Tarefa atualizada com sucesso");
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<?> deletar(@PathVariable Long Id){
        tarefaService.deletarTarefa(Id);
        return ResponseEntity.ok("Tarefa deletada com sucesso");
    }
}