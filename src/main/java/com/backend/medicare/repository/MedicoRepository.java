package com.backend.medicare.repository;

import com.backend.medicare.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    List<Medico> findByPerfilEspecialidad(String especialidad);

}