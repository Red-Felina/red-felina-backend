package com.redfelina.red_felina_backend.service;

import com.redfelina.red_felina_backend.model.Colonia;
import com.redfelina.red_felina_backend.repository.ColoniaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColoniaService {

    private final ColoniaRepository coloniaRepository;

    public ColoniaService(ColoniaRepository coloniaRepository) {
        this.coloniaRepository = coloniaRepository;
    }

    public Colonia crearColonia(Colonia colonia) {
        return coloniaRepository.save(colonia);
    }

    public List<Colonia> obtenerColoniasActivas() {
        return coloniaRepository.findByActivaTrue();
    }
}
