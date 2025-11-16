package com.exemplo.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.exemplo.app.model.Cliente;
import com.exemplo.app.service.ClienteService;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	@Autowired
	private ClienteService clienteService;

	@GetMapping
	public List<Cliente> listarTodos() {
		return clienteService.listarClientes();
	}

	@GetMapping("/{id}")
	public Cliente buscarPorId(@PathVariable("id") int id) {
		return clienteService.buscarPorId(id);
	}

	@PostMapping
	public Cliente salvar(@RequestBody Cliente cliente) {
		return clienteService.salvarCliente(cliente);
	}

	@DeleteMapping("/{id}")
	public void deletar(@PathVariable("id") int id) {
		clienteService.deletarCliente(id);
	}

	@PutMapping("/{id}")
	public Cliente atualizarCliente(@PathVariable("id") int id, @RequestBody Cliente clienteAtualizado) {
		Cliente clienteExistente = clienteService.buscarPorId(id);
		if (clienteExistente == null) {
			throw new RuntimeException("Cliente não encontrado com o ID: " + id);
		}
		// Atualizar os dados do cliente existente
		clienteExistente.setNome(clienteAtualizado.getNome());
		clienteExistente.setCpf(clienteAtualizado.getCpf());
		clienteExistente.setFone(clienteAtualizado.getFone());
		// Salvar as alterações
		return clienteService.salvarCliente(clienteExistente);
	}

	@GetMapping("/pesquisar")
	public List<Cliente> pesquisarPorNome(@RequestParam("nome") String nome) {
		return clienteService.buscarPorNome(nome);
	}
}