package com.redfelina.red_felina_backend.controller;

import com.redfelina.red_felina_backend.model.Colonia;
import com.redfelina.red_felina_backend.service.ColoniaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/colonias")
public class ColoniaController {

    private final ColoniaService coloniaService;

    public ColoniaController(ColoniaService coloniaService) {
        this.coloniaService = coloniaService;
    }

    @PostMapping
    public Colonia crearColonia(@RequestBody Colonia colonia) {
        return coloniaService.crearColonia(colonia);
    }

    @GetMapping("/activas")
    public List<Colonia> obtenerColoniasActivas() {
        return coloniaService.obtenerColoniasActivas();
    }
}
