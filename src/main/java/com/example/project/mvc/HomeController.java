package com.example.project.mvc;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.Produto;

@Controller
public class HomeController {
    private ArrayList<Produto> produtos = new ArrayList<>();

    private Produto produto = new Produto();
    private static final AtomicLong counter = new AtomicLong(0);

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("menssagem", "Bem vindo ao back-end com SpringMVC");
        model.addAttribute("produto", new Produto());
        model.addAttribute("produtos", produtos);
        return "index";
    }


    @PostMapping("/salvarProduto")
    public String salvarProduto(@ModelAttribute Produto parametroProduto){
        parametroProduto.setId(counter.incrementAndGet());
        produtos.add(parametroProduto);
        return "redirect:/";
    }

}
