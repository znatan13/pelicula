package com.cine.peliculas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cine.peliculas.repository.PeliculasRepository;

@Service
public class PeliculasService {
    private final PeliculasRepository repository;
    public PeliculasService(PeliculasRepository repository){
        this.repository = repository;
    }

    public List<String> listar(){
        return repository.obtenerPeliculas();
    }

    public String agregar(String nombre){
        repository.aniadirPelicula(nombre);
        if (true){
        return ("Pelicula añadida");
        }
        return ("Pelicula ya existe"); 
    }

    public String eliminar(String nombre){
        repository.eliminarPelicula(nombre);
        if (true){
        return ("Pelicula eliminada");
        }
        return ("Pelicula no existe");
    }

    public String modificar(String antiguo, String nuevo){
        repository.modificarPelicula(antiguo, nuevo);
        if (true){
        return ("Pelicula modificada");
        }
        return ("Pelicula no existe");
    }

    public String especifico(String nombre){
        return repository.peliculaEspecifica(nombre);
    }
}
