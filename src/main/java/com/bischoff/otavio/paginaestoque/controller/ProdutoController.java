package com.bischoff.otavio.paginaestoque.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProdutoController {
    
    @GetMapping("/index")
    public String home(Model model){

        //aqui eu tenho um atributo/a mensagem que ele tem
        model.addAttribute("message", "Bem-vindo ao estoque!");
        return "index";

    }


}
