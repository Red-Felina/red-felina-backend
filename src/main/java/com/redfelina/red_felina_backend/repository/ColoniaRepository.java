package com.redfelina.red_felina_backend.repository;

import com.redfelina.red_felina_backend.model.Colonia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ColoniaRepository extends JpaRepository<Colonia, Long> {
    List<Colonia> findByActivaTrue();
}
