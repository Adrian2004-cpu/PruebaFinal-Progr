package com.backend.medicare.service;

import com.backend.medicare.model.Paciente;
import com.backend.medicare.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id).orElse(null);
    }

    public Paciente guardar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public Paciente actualizar(Long id, Paciente paciente) {
        Paciente existente = pacienteRepository.findById(id).orElse(null);

        if (existente != null) {
            existente.setNombre(paciente.getNombre());
            existente.setCedula(paciente.getCedula());
            existente.setEdad(paciente.getEdad());
            return pacienteRepository.save(existente);
        }

        return null;
    }

    public void eliminar(Long id) {
        pacienteRepository.deleteById(id);
    }

    public List<Paciente> buscarNombre(String nombre) {
        return pacienteRepository.findByNombreContainingIgnoreCase(nombre);
    }
}