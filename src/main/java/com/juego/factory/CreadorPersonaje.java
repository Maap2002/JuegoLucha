package com.juego.factory;

import com.juego.model.Personaje;

// Factory Method base.
public abstract class CreadorPersonaje {
    public abstract Personaje crearPersonaje(String nombre);
}
