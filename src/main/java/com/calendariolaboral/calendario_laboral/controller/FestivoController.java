package com.calendariolaboral.calendario_laboral.controller;

import com.calendariolaboral.calendario_laboral.model.Festivo;
import com.calendariolaboral.calendario_laboral.service.FestivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/festivos")
@CrossOrigin(origins = "*")
public class FestivoController {

    @Autowired
    private FestivoService festivoService;

    // ============================================================
    // CRUD COMPLETO
    // ============================================================

    @GetMapping
    public List<Festivo> obtenerFestivos() {
        return festivoService.obtenerFestivos();
    }

    @GetMapping("/{id}")
    public Festivo obtenerFestivoPorId(@PathVariable Long id) {
        return festivoService.obtenerFestivo(id);
    }

    @PostMapping
    public Festivo crearFestivo(@RequestBody Festivo festivo) {
        return festivoService.crearFestivo(festivo);
    }

    @PutMapping("/{id}")
    public Festivo actualizarFestivo(@PathVariable Long id, @RequestBody Festivo festivo) {
        return festivoService.actualizarFestivo(id, festivo);
    }

    @DeleteMapping("/{id}")
    public void eliminarFestivo(@PathVariable Long id) {
        festivoService.eliminarFestivo(id);
    }

    // ============================================================
    // ENDPOINTS DEL ENUNCIADO
    // ============================================================

    // Validar si una fecha es festiva
    // Ejemplo: GET /festivos/es-festivo?fecha=2025-07-20&paisId=1
    @GetMapping("/es-festivo")
    public boolean esFestivo(@RequestParam String fecha, @RequestParam Integer paisId) {
        LocalDate fechaLocal = LocalDate.parse(fecha);
        return festivoService.isFestivo(fechaLocal, paisId);
    }

    // Obtener los festivos calculados de un país durante un año
    // Ejemplo: GET /festivos/festivos/1/2025
    @GetMapping("/festivos/{paisId}/{anio}")
    public List<Festivo> obtenerFestivosPorPaisYAnio(@PathVariable Integer paisId, @PathVariable Integer anio) {
        return festivoService.obtenerFestivosPorPaisYAnio(paisId, anio);
    }

    // Obtener calendario laboral completo (festivos, fines de semana, laborales)
    // Ejemplo: GET /festivos/calendario/1/2025
    @GetMapping("/calendario/{paisId}/{anio}")
    public Map<String, List<String>> obtenerCalendarioCompleto(
            @PathVariable Integer paisId, @PathVariable Integer anio) {
        return festivoService.obtenerCalendarioCompleto(paisId, anio);
    }

    // POST vacío por compatibilidad con frontend
    @PostMapping("/calendario/{paisId}/{anio}")
    public boolean generarCalendario(@PathVariable Integer paisId, @PathVariable Integer anio) {
        return true;
    }
}
