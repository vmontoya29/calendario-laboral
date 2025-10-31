package com.calendariolaboral.calendario_laboral.service;

import com.calendariolaboral.calendario_laboral.model.Festivo;
import com.calendariolaboral.calendario_laboral.repository.FestivoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;

@Service
public class FestivoService {

    @Autowired
    private FestivoRepository festivoRepository;

    // ============================================================
    // MÉTODOS CRUD COMPLETOS
    // ============================================================

    public List<Festivo> obtenerFestivos() {
        return festivoRepository.findAll();
    }

    public Festivo obtenerFestivo(Long id) {
        return festivoRepository.findById(id).orElse(null);
    }

    public Festivo crearFestivo(Festivo festivo) {
        return festivoRepository.save(festivo);
    }

    public Festivo actualizarFestivo(Long id, Festivo festivo) {
        festivo.setId(id);
        return festivoRepository.save(festivo);
    }

    public void eliminarFestivo(Long id) {
        festivoRepository.deleteById(id);
    }

    // ============================================================
    // CÁLCULO DE FECHAS SEGÚN TIPO DE FESTIVO
    // ============================================================

    /**
     * Calcula el Domingo de Pascua usando el algoritmo de Gauss (versión simplificada).
     */
    public LocalDate calcularDomingoDePascua(int anio) {
        int a = anio % 19;
        int b = anio % 4;
        int c = anio % 7;
        int d = (19 * a + 24) % 30;
        int dias = d + (2 * b + 4 * c + 6 * d + 5) % 7;
        return LocalDate.of(anio, 3, 15).plusDays(dias);
    }

    /**
     * Mueve una fecha al siguiente lunes si no cae lunes.
     */
    private LocalDate moverAlLunes(LocalDate fecha) {
        DayOfWeek dow = fecha.getDayOfWeek();
        return (dow == DayOfWeek.MONDAY) ? fecha : fecha.plusDays(8 - dow.getValue());
    }

    /**
     * Calcula todas las fechas festivas reales del año según la configuración de la tabla Festivo.
     */
    private List<LocalDate> calcularFechasFestivas(Integer paisId, int anio) {
        List<Festivo> lista = festivoRepository.findByPaisId(paisId);
        LocalDate pascua = calcularDomingoDePascua(anio);
        List<LocalDate> fechas = new ArrayList<>();

        for (Festivo f : lista) {
            if (f.getTipoFestivo() == null) continue;
            int tipo = f.getTipoFestivo().getId();
            LocalDate fecha = null;

            switch (tipo) {
                case 1: // Fijo
                    fecha = LocalDate.of(anio, f.getMes(), f.getDia());
                    break;

                case 2: // Ley Puente (mover al lunes)
                    fecha = moverAlLunes(LocalDate.of(anio, f.getMes(), f.getDia()));
                    break;

                case 3: // Relativo a Pascua
                    fecha = pascua.plusDays(f.getDiasPascua());
                    break;

                case 4: // Pascua + Ley Puente
                    fecha = moverAlLunes(pascua.plusDays(f.getDiasPascua()));
                    break;

                case 5: // Ley Puente Viernes (se traslada el viernes antes)
                    fecha = moverAlLunes(LocalDate.of(anio, f.getMes(), f.getDia())).minusDays(3);
                    break;
            }

            if (fecha != null) {
                fechas.add(fecha);
                f.setFecha(fecha); // útil si se devuelve en el controlador
            }
        }

        return fechas;
    }

    // ============================================================
    // CONSULTAS Y UTILIDADES
    // ============================================================

    /**
     * Verifica si una fecha específica es festiva para un país.
     */
    public boolean isFestivo(LocalDate fecha, Integer paisId) {
        return calcularFechasFestivas(paisId, fecha.getYear()).contains(fecha);
    }

    /**
     * Devuelve todos los festivos calculados de un país y año, con fechas calculadas (campo transient).
     */
    public List<Festivo> obtenerFestivosPorPaisYAnio(Integer paisId, Integer anio) {
        List<Festivo> lista = festivoRepository.findByPaisId(paisId);
        LocalDate pascua = calcularDomingoDePascua(anio);

        for (Festivo f : lista) {
            if (f.getTipoFestivo() == null) continue;
            int tipo = f.getTipoFestivo().getId();
            LocalDate fecha = null;

            switch (tipo) {
                case 1:
                    fecha = LocalDate.of(anio, f.getMes(), f.getDia());
                    break;
                case 2:
                    fecha = moverAlLunes(LocalDate.of(anio, f.getMes(), f.getDia()));
                    break;
                case 3:
                    fecha = pascua.plusDays(f.getDiasPascua());
                    break;
                case 4:
                    fecha = moverAlLunes(pascua.plusDays(f.getDiasPascua()));
                    break;
                case 5:
                    fecha = moverAlLunes(LocalDate.of(anio, f.getMes(), f.getDia())).minusDays(3);
                    break;
            }

            f.setFecha(fecha);
        }

        return lista;
    }

    // ============================================================
    // GENERAR CALENDARIO COMPLETO
    // ============================================================

    /**
     * Genera el calendario laboral del año, clasificando días como:
     * - Festivos
     * - Fines de semana
     * - Laborales
     */
    public Map<String, List<String>> obtenerCalendarioCompleto(Integer paisId, Integer anio) {
        Map<String, List<String>> calendario = new HashMap<>();
        calendario.put("Festivos", new ArrayList<>());
        calendario.put("Fines de semana", new ArrayList<>());
        calendario.put("Laborales", new ArrayList<>());

        Set<LocalDate> festivos = new HashSet<>(calcularFechasFestivas(paisId, anio));

        for (int mes = 1; mes <= 12; mes++) {
            for (int dia = 1; dia <= 31; dia++) {
                try {
                    LocalDate fecha = LocalDate.of(anio, mes, dia);

                    if (festivos.contains(fecha)) {
                        calendario.get("Festivos").add(fecha.toString());
                    } else if (fecha.getDayOfWeek() == DayOfWeek.SATURDAY ||
                               fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
                        calendario.get("Fines de semana").add(fecha.toString());
                    } else {
                        calendario.get("Laborales").add(fecha.toString());
                    }

                } catch (DateTimeException e) {
                    // Ignorar fechas no válidas (ej. 31 de febrero)
                }
            }
        }

        return calendario;
    }
}
