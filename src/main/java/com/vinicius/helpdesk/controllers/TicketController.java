package com.vinicius.helpdesk.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinicius.helpdesk.entities.Ticket;
import com.vinicius.helpdesk.services.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tickets")
public class TicketController {

	private final TicketService service;

	public TicketController(TicketService service) {
		this.service = service;
	}
	
	@PostMapping
	
	public Ticket postAdd(@RequestBody @Valid Ticket ticket) {
		return service.addTicket(ticket);
	}
	
	@GetMapping
	public List<Ticket> getAll() {
	    return service.getRegister();
	}
	
	@GetMapping("/{id}")
	public Ticket findByid(@PathVariable Long id) {
		return service.findByID(id);
	 }
	
	@PutMapping("/{id}")
	
	public Ticket updateTicket(@PathVariable Long id, @RequestBody @Valid Ticket ticket) {	
		return service.updateTicket(id, ticket);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTicket(@PathVariable Long id){ 
		service.deleteTicket(id);
		return ResponseEntity.noContent().build();
	}
	
}
