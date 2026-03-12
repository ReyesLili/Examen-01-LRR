package com.upiiz.examen;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class EventosController {

    private static List<Evento> listaEventos = new ArrayList<>();
    private static int contadorId = 1;

    // Constructor: carga 10 registros de ejemplo (se ejecuta una sola vez)
    public EventosController() {
        if (listaEventos.isEmpty()) {
            listaEventos.add(new Evento(contadorId++, "Concierto de Rock", "Estadio Azteca", LocalDate.of(2026, 4, 5), 80000));
            listaEventos.add(new Evento(contadorId++, "Festival de Jazz", "Parque Lincoln", LocalDate.of(2026, 5, 12), 5000));
            listaEventos.add(new Evento(contadorId++, "Expo Tecnológica", "Centro de Convenciones", LocalDate.of(2026, 3, 20), 2000));
            listaEventos.add(new Evento(contadorId++, "Maratón Ciudad", "Avenida Reforma", LocalDate.of(2026, 6, 15), 15000));
            listaEventos.add(new Evento(contadorId++, "Conferencia IA", "Auditorio IPN", LocalDate.of(2026, 7, 10), 1000));
            listaEventos.add(new Evento(contadorId++, "Feria del Libro", "Zócalo", LocalDate.of(2026, 8, 1), 3000));
            listaEventos.add(new Evento(contadorId++, "Show de Fuegos Artificiales", "Malecón", LocalDate.of(2026, 9, 16), 25000));
            listaEventos.add(new Evento(contadorId++, "Torneo de Esports", "Arena CDMX", LocalDate.of(2026, 10, 20), 12000));
            listaEventos.add(new Evento(contadorId++, "Seminario de Emprendedores", "Hotel Hilton", LocalDate.of(2026, 11, 5), 800));
            listaEventos.add(new Evento(contadorId++, "Carnaval Cultural", "Plaza Mayor", LocalDate.of(2026, 2, 25), 10000));
        }
    }

    @GetMapping("/eventos")
    public String listar(Model model) {
        model.addAttribute("eventos", listaEventos);
        return "lista";
    }

    @GetMapping("/eventos/nuevo")
    public String mostrarNuevo(Model model) {
        model.addAttribute("evento", new Evento());
        return "crear";
    }

    @PostMapping("/eventos/nuevo")
    public String guardarNuevo(@ModelAttribute("evento") Evento evento) {
        evento.setId(contadorId++);
        listaEventos.add(evento);
        return "redirect:/eventos";
    }

    @GetMapping("/eventos/editar/{id}")
    public String mostrarEditar(@PathVariable("id") int id, Model model) {
        Optional<Evento> eventoOpt = listaEventos.stream().filter(e -> e.getId() == id).findFirst();
        if (eventoOpt.isPresent()) {
            model.addAttribute("evento", eventoOpt.get());
            return "editar";
        }
        return "redirect:/eventos";
    }

    @PostMapping("/eventos/editar/{id}")
    public String actualizar(@PathVariable("id") int id, @ModelAttribute("evento") Evento eventoActualizado) {
        for (Evento e : listaEventos) {
            if (e.getId() == id) {
                e.setNombre(eventoActualizado.getNombre());
                e.setLugar(eventoActualizado.getLugar());
                e.setFecha(eventoActualizado.getFecha());
                e.setCapacidad(eventoActualizado.getCapacidad());
                break;
            }
        }
        return "redirect:/eventos";
    }

    @GetMapping("/eventos/eliminar/{id}")
    public String mostrarEliminar(@PathVariable("id") int id, Model model) {
        Optional<Evento> eventoOpt = listaEventos.stream().filter(e -> e.getId() == id).findFirst();
        if (eventoOpt.isPresent()) {
            model.addAttribute("evento", eventoOpt.get());
            return "eliminar";
        }
        return "redirect:/eventos";
    }

    @PostMapping("/eventos/eliminar/{id}")
    public String eliminar(@PathVariable("id") int id) {
        listaEventos.removeIf(e -> e.getId() == id);
        return "redirect:/eventos";
    }
}