package com.mycompany.Laboral.Controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class InicioController {
    @GetMapping("/inicio.htm")
    public ModelAndView mostrarInicio() {
        return new ModelAndView("menu");
    }
}
