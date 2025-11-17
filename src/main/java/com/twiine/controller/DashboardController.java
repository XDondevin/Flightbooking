package com.twiine.controller;

import com.twiine.model.Ticket;
import com.twiine.service.TicketService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private TicketService ticketService;

    @GetMapping
    public String showDashboard(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/auth/login";
        }

        List<Ticket> allTickets = ticketService.getAllTickets();
        long totalTickets = ticketService.getTotalTicketCount();
        long confirmedTickets = ticketService.getConfirmedTicketCount();

        // Group tickets by owner (user)
        Map<String, Long> ticketsByOwner = allTickets.stream()
                .collect(Collectors.groupingBy(
                        ticket -> ticket.getUser().getFullName() + " (" + ticket.getUser().getUsername() + ")",
                        Collectors.counting()
                ));

        model.addAttribute("totalTickets", totalTickets);
        model.addAttribute("confirmedTickets", confirmedTickets);
        model.addAttribute("ticketsByOwner", ticketsByOwner);
        model.addAttribute("allTickets", allTickets);
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("fullName", session.getAttribute("fullName"));

        return "dashboard";
    }
}


