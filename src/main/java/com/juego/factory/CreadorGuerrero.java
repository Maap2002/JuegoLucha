package com.juego.factory;

import com.juego.decorator.GuerreroDecorator;
import com.juego.model.Personaje;
import com.juego.model.PersonajeBase;

// Creador concreto de Guerrero: personaje base + decorator de guerrero.
public class CreadorGuerrero extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje(String nombre) {
        return new GuerreroDecorator(new PersonajeBase(nombre + " (Guerrero)"));
    }
}
