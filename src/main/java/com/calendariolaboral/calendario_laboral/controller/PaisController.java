package com.calendariolaboral.calendario_laboral.controller;

import com.calendariolaboral.calendario_laboral.model.Pais;
import com.calendariolaboral.calendario_laboral.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paises")
public class PaisController {

    @Autowired
    private PaisService paisService;

    @GetMapping
    public List<Pais> obtenerPaises() {
        return paisService.obtenerPaises();
    }

    @PostMapping
    public Pais crearPais(@RequestBody Pais pais) {
        return paisService.crearPais(pais);
    }

    @PutMapping("/{id}")
    public Pais actualizarPais(@PathVariable Integer id, @RequestBody Pais pais) {
        return paisService.actualizarPais(id, pais);
    }

    @DeleteMapping("/{id}")
    public void eliminarPais(@PathVariable Integer id) {
        paisService.eliminarPais(id);
    }
}
