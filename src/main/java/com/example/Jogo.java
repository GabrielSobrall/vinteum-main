package com.example;

public class Jogo {
    protected Monte monte = new Monte();
    protected Jogador jogador = new Jogador();
    protected Computador computador = new Computador();

    public Jogo() {
        monte.embaralhar();
    }

    public Carta distribuiCartaParaJogador(Jogador jogador) {
        if (jogador.parou())
            return null;

        Carta carta = monte.virar();
        if (carta != null) {
            jogador.receberCarta(carta);
        }
        return carta;
    }

    public boolean acabou() {
        boolean todosPararam = jogador.parou() && computador.parou();
        boolean alguemEstourou = jogador.getPontos() > 21 || computador.getPontos() > 21;
        return todosPararam || alguemEstourou;
    }

    public String resultado(){
        if(jogador.getPontos() > 21){
            return "Você Perdeu!";
        } else if (computador.getPontos() > 21) {
            return " Você Venceu!";
        } else if (jogador.getPontos() > computador.getPontos()) {
            return "Você Venceu!";
        } else if (computador.getPontos() > jogador.getPontos()) {
            return "Você Perdeu!";
        } else {
            return "Empate!";
        }
    }

    public Jogador getJogador() {
        return jogador;
    }

    public Computador getComputador() {
        return computador;
    }


}