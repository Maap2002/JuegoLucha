package com.juego.factory;

import com.juego.model.Normal;
import com.juego.model.Personaje;

// Creador concreto de Normal: 100 HP y dano de 10 a 30.
public class CreadorNormal extends CreadorPersonaje {
    @Override
    public Personaje crearPersonaje(String nombre) {
        return new Normal(nombre + " (Normal)");
    }
}
