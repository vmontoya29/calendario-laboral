package com.calendariolaboral.calendario_laboral.repository;

import com.calendariolaboral.calendario_laboral.model.Festivo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FestivoRepository extends JpaRepository<Festivo, Long> {
    List<Festivo> findByPaisId(Integer paisId);
}
