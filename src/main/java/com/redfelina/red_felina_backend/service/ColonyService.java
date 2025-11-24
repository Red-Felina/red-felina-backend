package com.redfelina.red_felina_backend.service;

import com.redfelina.red_felina_backend.model.Colony;
import com.redfelina.red_felina_backend.repository.ColonyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ColonyService {

    private final ColonyRepository colonyRepository;

    
    public Colony createColony(Colony colony) {
        return colonyRepository.save(colony);
    }

    
    public List<Colony> getAllColonies() {
        return colonyRepository.findAll();
    }

    public Colony getColonyById(Long id) {
        return colonyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("La colonia no existe"));
    }

    
    public Colony updateColony(Long id, Colony updatedColony) {
        Colony colony = getColonyById(id);

        colony.setName(updatedColony.getName());
        colony.setLocation(updatedColony.getLocation());
        colony.setDescription(updatedColony.getDescription());

        return colonyRepository.save(colony);
    }

    
    public void deleteColony(Long id) {
        if (!colonyRepository.existsById(id)) {
            throw new RuntimeException("La colonia no existe");
        }
        colonyRepository.deleteById(id);
    }
}
