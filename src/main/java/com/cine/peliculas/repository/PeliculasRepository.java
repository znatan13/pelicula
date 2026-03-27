package com.cine.peliculas.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class PeliculasRepository {

    private List<String> peliculas = new ArrayList<>();
    public PeliculasRepository(){
        peliculas.add("Scary Movie 4");
    }

    public List<String> obtenerPeliculas(){
        return peliculas;
    }

    public void aniadirPelicula(String nombre){
        if (peliculas.contains(nombre) == false){
            peliculas.add(nombre);
        }
    }

    public void eliminarPelicula(String nombre){
        int index = peliculas.indexOf(nombre);
        if (index != -1){
        peliculas.remove(nombre);
        }
    }

    public void modificarPelicula(String antiguo,String nuevo){
        int index = peliculas.indexOf(antiguo);
        if (index != -1){
            peliculas.set(index, nuevo);
        }
    }

    public String peliculaEspecifica(String nombre){
        if (peliculas.contains(nombre)){
            return nombre;
        }
        return ("Pelicula no existe");
    }
}
