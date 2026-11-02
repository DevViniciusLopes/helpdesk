package com.vinicius.helpdesk.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.vinicius.helpdesk.entities.Ticket;
import com.vinicius.helpdesk.repositories.TicketRepository;

@Service
public class TicketService {

	private final TicketRepository repository;

	public TicketService(TicketRepository repository) {
		this.repository = repository;
	}
	
	 
	 public List<Ticket> getRegister() {
		 return repository.findAll();
		 
	 }
	 
	 public Ticket addTicket(Ticket ticket) {
		 return repository.save(ticket);
	 }
	 
	 public Ticket findByID(Long id){
		 return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Ticket not found"));
	 }
	 
	 public Ticket updateTicket(Long id, Ticket ticket) {
		  Ticket realticket = findByID(id);
		  realticket.setTitle(ticket.getTitle());
		  realticket.setDescription(ticket.getDescription());
		  realticket.setStatus(ticket.getStatus());
		  return repository.save(realticket); 
	 }
	 
	 public void deleteTicket(Long id) {
		 findByID(id);
		 repository.deleteById(id);
	 }
	
}
