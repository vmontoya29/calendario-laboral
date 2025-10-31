package com.calendariolaboral.calendario_laboral.controller;

import com.calendariolaboral.calendario_laboral.model.TipoFestivo;
import com.calendariolaboral.calendario_laboral.service.TipoFestivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos-festivos")
public class TipoFestivoController {

    @Autowired
    private TipoFestivoService tipoFestivoService;

    @GetMapping
    public List<TipoFestivo> obtenerTiposFestivos() {
        return tipoFestivoService.obtenerTiposFestivos();
    }

    @PostMapping
    public TipoFestivo crearTipoFestivo(@RequestBody TipoFestivo tipoFestivo) {
        return tipoFestivoService.crearTipoFestivo(tipoFestivo);
    }

    @PutMapping("/{id}")
    public TipoFestivo actualizarTipoFestivo(@PathVariable Integer id, @RequestBody TipoFestivo tipoFestivo) {
        return tipoFestivoService.actualizarTipoFestivo(id, tipoFestivo);
    }

    @DeleteMapping("/{id}")
    public void eliminarTipoFestivo(@PathVariable Integer id) {
        tipoFestivoService.eliminarTipoFestivo(id);
    }
}
