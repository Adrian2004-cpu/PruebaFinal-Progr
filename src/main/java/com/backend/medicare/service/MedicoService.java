package com.backend.medicare.service;

import com.backend.medicare.model.Medico;
import com.backend.medicare.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    public Medico buscarPorId(Long id) {
        return medicoRepository.findById(id).orElse(null);
    }

    public Medico guardar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public Medico actualizar(Long id, Medico medico) {
        Medico existente = medicoRepository.findById(id).orElse(null);

        if (existente != null) {
            existente.setNombre(medico.getNombre());
            existente.setPerfil(medico.getPerfil());
            return medicoRepository.save(existente);
        }

        return null;
    }

    public void eliminar(Long id) {
        medicoRepository.deleteById(id);
    }

    public List<Medico> buscarEspecialidad(String especialidad) {
        return medicoRepository.findByPerfilEspecialidad(especialidad);
    }
}