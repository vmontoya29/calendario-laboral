package com.calendariolaboral.calendario_laboral.service;

import com.calendariolaboral.calendario_laboral.model.TipoFestivo;
import com.calendariolaboral.calendario_laboral.repository.TipoFestivoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoFestivoService {

    @Autowired
    private TipoFestivoRepository tipoFestivoRepository;

    public List<TipoFestivo> obtenerTiposFestivos() {
        return tipoFestivoRepository.findAll();
    }

    public TipoFestivo crearTipoFestivo(TipoFestivo tipoFestivo) {
        return tipoFestivoRepository.save(tipoFestivo);
    }

    public TipoFestivo actualizarTipoFestivo(Integer id, TipoFestivo tipoFestivo) {
        tipoFestivo.setId(id);
        return tipoFestivoRepository.save(tipoFestivo);
    }

    public void eliminarTipoFestivo(Integer id) {
        tipoFestivoRepository.deleteById(id);
    }
}
