package com.twiine.controller;

import com.twiine.model.Ticket;
import com.twiine.model.User;
import com.twiine.service.TicketService;
import com.twiine.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @Autowired
    private UserService userService;

    @GetMapping("/book")
    public String showBookTicketForm(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("ticket", new Ticket());
        return "book-ticket";
    }

    @PostMapping("/book")
    public String bookTicket(@Valid Ticket ticket, BindingResult result, Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/auth/login";
        }

        if (result.hasErrors()) {
            return "book-ticket";
        }

        Optional<User> user = userService.findById(userId);
        if (user.isEmpty()) {
            model.addAttribute("error", "User not found");
            return "book-ticket";
        }

        ticket.setUser(user.get());
        ticket.setStatus("CONFIRMED");
        ticketService.createTicket(ticket);
        return "redirect:/tickets/my-tickets";
    }

    @GetMapping("/my-tickets")
    public String showMyTickets(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/auth/login";
        }

        Optional<User> user = userService.findById(userId);
        if (user.isEmpty()) {
            return "redirect:/auth/login";
        }

        List<Ticket> tickets = ticketService.getTicketsByUser(user.get());
        model.addAttribute("tickets", tickets);
        return "my-tickets";
    }
}


