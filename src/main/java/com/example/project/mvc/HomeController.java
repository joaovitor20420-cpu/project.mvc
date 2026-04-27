package com.example.project.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.Produto;

@Controller
public class HomeController {

    private Produto produto = new Produto();

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("menssagem", "Bem vindo ao back-end com SpringMVC");
        model.addAttribute("produto", produto);
        return "index";
    }

    @GetMapping("/produto")
    public String produto(@ModelAttribute Produto produto){
        System.out.println("nome: " + produto.getNome());
        System.out.println("preco: " + produto.getPreco());
        this.produto = produto;
        return "redirect:/";
    }
}
