package com.twiine.service;

import com.twiine.model.Ticket;
import com.twiine.model.User;
import com.twiine.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public List<Ticket> getTicketsByUser(User user) {
        return ticketRepository.findByUserOrderByFlightDateDesc(user);
    }

    public Optional<Ticket> getTicketById(Long id) {
        return ticketRepository.findById(id);
    }

    public long getTotalTicketCount() {
        return ticketRepository.count();
    }

    public long getConfirmedTicketCount() {
        return ticketRepository.countByStatus("CONFIRMED");
    }

    public void deleteTicket(Long id) {
        if (!ticketRepository.existsById(id)) {
            throw new RuntimeException("Ticket not found with id: " + id);
        }
        ticketRepository.deleteById(id);
    }
}


