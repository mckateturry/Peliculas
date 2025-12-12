package com.movie.controladores;

import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.ArrayList;

@RestController
@RequestMapping("/peliculas")
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<>();

    // Constructor para llenar datos de prueba
    public ControladorPeliculas() {
        listaPeliculas.put("Interestellar", "Christopher Nolan");
        listaPeliculas.put("High School Musical", "Kenny Ortega");
        listaPeliculas.put("Tarzan", "Kevin Lima");
        listaPeliculas.put("Mulan", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");
        listaPeliculas.put("Big Hero 6", "Don Hall");
    }

    // 1. Obtener todas las películas
    @GetMapping
    public String obtenerTodasLasPeliculas() {
        StringBuilder sb = new StringBuilder("Lista de películas:\n");
        listaPeliculas.forEach((pelicula, director) ->
            sb.append(pelicula).append(" - ").append(director).append("\n")
        );
        return sb.toString();
    }

    // 2. Obtener película x nombre
    @GetMapping("/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre) {
        if (listaPeliculas.containsKey(nombre)) {
            return nombre + " - Director: " + listaPeliculas.get(nombre);
        }
        return "La película no se encuentra en nuestra lista.";
    }

    // 3. Obtener películas x director
    @GetMapping("/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre) {
        ArrayList<String> peliculas = new ArrayList<>();
        listaPeliculas.forEach((pelicula, director) -> {
            if (director.equalsIgnoreCase(nombre)) {
                peliculas.add(pelicula);
            }
        });

        if (peliculas.isEmpty()) {
            return "No contamos con películas con ese director en nuestra lista.";
        }
        return "Películas de " + nombre + ": " + String.join(", ", peliculas);
    }
}
