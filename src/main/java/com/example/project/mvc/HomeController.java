package com.example.project.mvc;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Produto;
import jakarta.validation.Valid;

@Controller
public class HomeController {
    private ArrayList<Produto> produtos = new ArrayList<>();
    private static final AtomicLong counter = new AtomicLong(0);

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("menssagem", "Bem vindo ao back-end com SpringMVC");
        model.addAttribute("produto", new Produto());
        model.addAttribute("produtos", produtos);
        return "index";
    }

    @PostMapping("/salvarProduto")
    public String salvarProduto(@Valid @ModelAttribute Produto parametroProduto,
                                BindingResult result,
                                Model model) {
        // Se houver erros de validação, volta pro formulário com os erros
        if (result.hasErrors()) {
            model.addAttribute("produto", parametroProduto);
            model.addAttribute("produtos", produtos);
            return "index";
        }

        if (parametroProduto.getId() != null) {
            // Editar: encontra o produto pelo ID e substitui
            for (int i = 0; i < produtos.size(); i++) {
                if (produtos.get(i).getId().equals(parametroProduto.getId())) {
                    produtos.set(i, parametroProduto);
                    break;
                }
            }
        } else {
            // Criar: gera novo ID e adiciona
            parametroProduto.setId(counter.incrementAndGet());
            produtos.add(parametroProduto);
        }
        return "redirect:/";
    }

    @GetMapping("/editarProduto/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (produto == null) {
            return "redirect:/";
        }

        model.addAttribute("produto", produto);
        model.addAttribute("produtos", produtos);
        return "index";
    }

    @PostMapping("/deletarProduto/{id}")
    public String deletarProduto(@PathVariable Long id) {
        produtos.removeIf(p -> p.getId().equals(id));
        return "redirect:/";
    }
}
