package com.example.viewfeignclient.controller;


import com.example.viewfeignclient.external.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    MessageService _messageService;

    @RequestMapping("/display")
    public String Show()
    {
        System.out.println("This debug pointer 1");
        return "Show";
    }

    @GetMapping("/")
    public String loadForm() {
        return "Input";   // loads input.jsp
    }

    @PostMapping("/submit")
    public String processInput(
            @RequestParam("message") String message,
            Model model) {

       String response =  _messageService.postMessage(message);

        model.addAttribute("msg", response);
        return "Result";  // loads result.jsp
    }
}
