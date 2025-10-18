package com.example;

import java.util.ArrayList;
import java.util.List;

public class Jogador {
    private int pontos = 0;
    private List<Carta> carta = new ArrayList<>();
    private boolean parou = false;

    public void receberCarta(Carta carta) {
        this.carta.add(carta);
        pontos += carta.getNumero();
    }

    public void parar() {
        this.parou = true;
    }

    public int getPontos() {
        return pontos;
    }

    public List<Carta> getCartas() {
        return carta;
    }

    public boolean parou() {
        return parou;
    }


}



