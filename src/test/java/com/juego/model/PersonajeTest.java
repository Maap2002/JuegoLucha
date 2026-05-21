package com.juego.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PersonajeTest {
    @Test
    void normalEmpiezaConCienHp() {
        Personaje normal = new Normal("Jugador");

        assertEquals(100, normal.getPuntosDeVida());
        assertTrue(normal.estaVivo());
    }

    @Test
    void recibirDanoReduceLaVida() {
        Personaje normal = new Normal("Jugador");

        normal.recibirDano(25);

        assertEquals(75, normal.getPuntosDeVida());
    }

    @Test
    void laVidaNoBajaDeCero() {
        Personaje normal = new Normal("Jugador");

        normal.recibirDano(150);

        assertEquals(0, normal.getPuntosDeVida());
        assertFalse(normal.estaVivo());
    }
}
