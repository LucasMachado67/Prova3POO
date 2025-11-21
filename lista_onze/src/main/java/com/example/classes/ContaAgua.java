package com.example.classes;

import com.example.intefaces.Pagavel;

public class ContaAgua implements Pagavel{

    private int metrosCubicos;
    private double precoMetroCubico;

    public ContaAgua(int metrosCubicos, double precoMetroCubico){
        setMetrosCubicos(metrosCubicos);
        setPrecoMetroCubico(precoMetroCubico);
    }

    public int getMetrosCubicos() {
        return metrosCubicos;
    }
    public void setMetrosCubicos(int metrosCubicos) {
        this.metrosCubicos = metrosCubicos;
    }
    public double getPrecoMetroCubico() {
        return precoMetroCubico;
    }
    public void setPrecoMetroCubico(double precoMetroCubico) {
        this.precoMetroCubico = precoMetroCubico;
    }

    public double contaAgua(int metrosCubicos, double precoMetroCubico){
        return metrosCubicos * precoMetroCubico;
    }

    @Override
    public double calcularValorPagar() {
        double valorTotal = contaAgua(this.getMetrosCubicos(), this.getPrecoMetroCubico());
        System.out.println("O valor total da conta de água é de: " + valorTotal);
        return valorTotal;
    }
}
