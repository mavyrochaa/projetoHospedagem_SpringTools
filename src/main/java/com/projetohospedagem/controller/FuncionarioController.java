package com.projetohospedagem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetohospedagem.entity.Funcionario;
import com.projetohospedagem.service.FuncionarioService;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {

	private final FuncionarioService funcionarioService;

	    public FuncionarioController(FuncionarioService funcionarioService) {
	        this.funcionarioService = funcionarioService;
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Funcionario>> buscarTodos() {
	        return ResponseEntity.ok(funcionarioService.buscarTodos());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Funcionario> buscarPorId(@PathVariable Long id) {
	        Funcionario funcionario = funcionarioService.buscarPorId(id);

	        if (funcionario != null)
	            return ResponseEntity.ok(funcionario);

	        return ResponseEntity.notFound().build();
	    }

	    @PostMapping("/")
	    public ResponseEntity<Funcionario> salvar(@RequestBody Funcionario funcionario) {
	        return ResponseEntity
	                .status(HttpStatus.CREATED)
	                .body(funcionarioService.salvar(funcionario));
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Funcionario> atualizar(
	            @PathVariable Long id,
	            @RequestBody Funcionario funcionario) {

	        Funcionario atualizado = funcionarioService.atualizar(id, funcionario);

	        if (atualizado != null)
	            return ResponseEntity.ok(atualizado);

	        return ResponseEntity.notFound().build();
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletar(@PathVariable Long id) {

	        if (funcionarioService.deletar(id))
	            return ResponseEntity.noContent().build();

	        return ResponseEntity.notFound().build();
	    }
}
