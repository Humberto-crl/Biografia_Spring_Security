package com.humbertoperez.biografiasecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MeDescriboController {

    @GetMapping("/biografia")
    public String verBiografia(Model model) {

        String nombre = "Humberto Alessandro Pérez González";

        String descripcion = "Tengo 17 años, nací el 20/03/2009. "
                + "Mis padres son de Guatemala y el Salvador, "
                + "tengo dos hermanos varones. "
                + "Elegí la carrera de Périto en Informatica, "
                + "por que me llamá la atención de Programar "
                + "Páginas Web, Análizar Datos. "
                + "De pequeño mirabá a mi Papá trabajar pero no "
                + "programando si no en el área de CiberSeguridad "
                + "un primo de mi Papá si que era un programador "
                + "cuando terminó sus prácticas ahí mismo empezó "
                + "a trabajar. "
                + "Mi gran aspiración es trabajar en lugar muy "
                + "importante. "
                + "Mi sueño es ser un Gran Programador. "
                + "Y también aportar en mi casa con el furto de mi "
                + "trabajo";

        model.addAttribute("nombre", nombre);
        model.addAttribute("descripcion", descripcion);

        return "biografia";
    }
}
