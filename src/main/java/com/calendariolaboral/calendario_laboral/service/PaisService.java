package com.calendariolaboral.calendario_laboral.service;

import com.calendariolaboral.calendario_laboral.model.Pais;
import com.calendariolaboral.calendario_laboral.repository.PaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisService {

    @Autowired
    private PaisRepository paisRepository;

    public List<Pais> obtenerPaises() {
        return paisRepository.findAll();
    }

    public Pais crearPais(Pais pais) {
        return paisRepository.save(pais);
    }

    public Pais actualizarPais(Integer id, Pais pais) {
        pais.setId(id);
        return paisRepository.save(pais);
    }

    public void eliminarPais(Integer id) {
        paisRepository.deleteById(id);
    }
}
