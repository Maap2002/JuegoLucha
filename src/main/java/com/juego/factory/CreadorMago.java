package com.juego.factory;

import com.juego.decorator.MagoDecorator;
import com.juego.model.Personaje;
import com.juego.model.PersonajeBase;

// Creador concreto de Mago: personaje base + decorator de mago.
public class CreadorMago extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje(String nombre) {
        return new MagoDecorator(new PersonajeBase(nombre + " (Mago)"));
    }
}
