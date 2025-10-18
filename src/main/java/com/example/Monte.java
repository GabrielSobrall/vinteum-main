package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Monte {
    private List<Carta> carta = new ArrayList<>();

    public Monte() {
        for (Naipe naipe : Naipe.values()) {
            for (int i = 1; i <= 13; i++) {
                Carta carta = new Carta(i, naipe);
                this.carta.add(carta);
            }
        }
    }

    public void embaralhar() {
        Collections.shuffle(carta);
    }

    public Carta virar() {
        return carta.remove(0);
    }
}