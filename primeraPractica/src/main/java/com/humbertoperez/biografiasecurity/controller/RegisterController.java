package com.humbertoperez.biografiasecurity.controller;

import com.humbertoperez.biografiasecurity.entity.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    @GetMapping("/register")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "register";
    }

    @PostMapping("/register")
    public String procesar(@ModelAttribute Usuario usuario, Model model) {

        System.out.println("Nuevo Usuario: ");
        System.out.println(usuario.getNombre());
        System.out.println(usuario.getEmail());

        model.addAttribute("mensaje", "Registro Existoso!");

        return "redirect:/login";
    }
}
