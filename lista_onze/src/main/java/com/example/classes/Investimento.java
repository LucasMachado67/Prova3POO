package com.example.classes;

import com.example.intefaces.Pagavel;

public class Investimento implements Pagavel{

    private double saldo;
    
    public Investimento(double saldo){
        setSaldo(saldo);
    }

    @Override
    public double calcularValorPagar() {
        throw new UnsupportedOperationException("Unimplemented method 'calcularValorPagar'");
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

}
