package com.redfelina.red_felina_backend.controller;

import com.redfelina.red_felina_backend.model.Colony;
import com.redfelina.red_felina_backend.repository.ColonyRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/colonies")
@CrossOrigin(origins = "*")
public class ColonyController {

    private final ColonyRepository colonyRepository;

    public ColonyController(ColonyRepository colonyRepository) {
        this.colonyRepository = colonyRepository;
    }

    // Crear colonia
    @PostMapping
    public Colony createColony(@RequestBody Colony colony) {
        return colonyRepository.save(colony);
    }

    @GetMapping
    public List<Colony> getAllColonies() {
        return colonyRepository.findAll();
    }

    @GetMapping("/count")
    public Map<String, Object> countColonies() {
        List<Colony> colonies = colonyRepository.findAll();
        Map<String, Object> resumen = new HashMap<>();
        resumen.put("total", colonies.size());
        resumen.put("detalle", colonies.stream()
                .map(Colony::getName)
                .collect(Collectors.joining(", ")));
        return resumen;
    }
}
