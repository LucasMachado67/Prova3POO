package com.example.classes;

public class PrevidenciaPrivada extends Investimento{

    private double valor;

    public PrevidenciaPrivada(double saldo, double valor){
        super(saldo);
        setValor(valor);
    }

    public double calcularValorPagar(){
        return this.investir(this.getValor());
    }

    public double investir(double valor){
        double saldo = this.getSaldo() - valor;
        System.out.println("Investimento efetuado no valor de: " + saldo);
        setSaldo(saldo);
        return saldo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

}
