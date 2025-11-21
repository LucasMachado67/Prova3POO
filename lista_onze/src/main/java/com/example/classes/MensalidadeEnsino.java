package com.example.classes;

import com.example.intefaces.Pagavel;

public class MensalidadeEnsino implements Pagavel {

    private int nrCreditos;
    private double precoCredito;

    public MensalidadeEnsino(int nrCreditos, double precoCredito) {
        this.nrCreditos = nrCreditos;
        this.precoCredito = precoCredito;
    }

    public int getNrCreditos() {
        return nrCreditos;
    }

    public void setNrCreditos(int nrCreditos) {
        this.nrCreditos = nrCreditos;
    }

    public double getPrecoCredito() {
        return precoCredito;
    }

    public void setPrecoCredito(double precoCredito) {
        this.precoCredito = precoCredito;
    }

    public double mensalidadeEnsino(int nrCreditos, double precoCredito){
        return nrCreditos * precoCredito;
    }

    @Override
    public double calcularValorPagar() {
        double valorTotal = mensalidadeEnsino(this.getNrCreditos(), this.getPrecoCredito());
        System.out.println("O valor total da mensalidade de ensino é de: " + valorTotal);
        return valorTotal;
    }
    
}
