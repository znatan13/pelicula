package com.cine.peliculas.controller;

import com.cine.peliculas.PeliculasApplication;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cine.peliculas.service.PeliculasService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/peliculas")
public class PeliculasController {
    private final PeliculasService service;
    public PeliculasController(PeliculasService service, PeliculasApplication peliculasApplication){
        this.service = service;
    }

    @GetMapping("/lista")
    public List<String> Listar(){
        return service.listar();
    }
    

    @PostMapping("/agregar")
    public void aniadir(@RequestBody java.util.Map<String,String> body) {
        String nombre = body.get("nombre");
            service.agregar(nombre);

    }
    
    @PutMapping("/cambiar")
    public void modificar(@RequestBody Map<String, String>body) {
        String antiguo = body.get("antiguo");
        String nuevo = body.get("nuevo");
        service.modificar(antiguo, nuevo);

    }

    @DeleteMapping("/eliminar/{nombre}")
    public void eliminar(@PathVariable String nombre){
        service.eliminar(nombre);
    }

    @GetMapping("/lista/{nombre}")
    public String buscarEspecifico(@PathVariable String nombre){
        return service.especifico(nombre);
    }
    
    
}
