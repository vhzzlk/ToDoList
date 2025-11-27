package com.ToDo.list.controller;

import com.ToDo.list.dto.TarefaDTO;
import com.ToDo.list.dto.UsuarioDTO;
import com.ToDo.list.entity.Usuario;
import com.ToDo.list.repository.UsuarioRepository;
import com.ToDo.list.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criarUsuario(@Valid @RequestBody UsuarioDTO dto) {
        usuarioService.criarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário criado com sucesso");
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listarUsuarios(){
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }
    @GetMapping("/{Id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long Id){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorId(Id));
    }

    @PutMapping("/{Id}")
    public ResponseEntity<?> atualizar(@PathVariable Long Id,@Valid @RequestBody UsuarioDTO dto){
        usuarioService.atualizarUsuario(Id,dto);
        return ResponseEntity.ok("Tarefa atualizada com sucesso");
    }

    @DeleteMapping("/{Id}")
    public ResponseEntity<?> deletar(@PathVariable Long Id){
        usuarioService.deletarUsuario(Id);
        return ResponseEntity.ok("Tarefa deletada com sucesso");
    }
}
