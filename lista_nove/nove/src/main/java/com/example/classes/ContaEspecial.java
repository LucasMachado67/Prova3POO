package com.example.classes;

public class ContaEspecial extends ContaBancaria{

    private double limiteCredito;

    public ContaEspecial(String numero, double saldo,Cliente titular, double limiteCredito) {
        super(numero, saldo, titular); 
        this.limiteCredito = limiteCredito;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }

    @Override
    public double sacar(double valor){

        double saldoTotalDisponivel = this.getSaldo() + limiteCredito;

        if(saldoTotalDisponivel< valor){
            throw new IllegalArgumentException("Valor maior que o limite de Crédito");
        }
        this.setSaldo(this.getSaldo() - valor);
        System.out.println("SALDO: " + this.getSaldo());
        return this.getSaldo();
    }

    
}
