package com.zooapi.servicio;

import com.zooapi.repositorio.HabitatRepositorio;
import org.springframework.stereotype.Service;

@Service //a este tipo de capas no se le ponen setters y getters porque son capas con funcionalidades más que instanciarlas
public class HabitatServicio {

    private final HabitatRepositorio habitatRepositorio;

    public HabitatServicio(HabitatRepositorio habitatRepositorio) {
        this.habitatRepositorio = habitatRepositorio;
    }



}
