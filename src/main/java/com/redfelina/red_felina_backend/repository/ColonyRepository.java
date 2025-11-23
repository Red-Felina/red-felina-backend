package com.redfelina.red_felina_backend.repository;

import com.redfelina.red_felina_backend.model.Colony;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColonyRepository extends JpaRepository<Colony, Long> {
}