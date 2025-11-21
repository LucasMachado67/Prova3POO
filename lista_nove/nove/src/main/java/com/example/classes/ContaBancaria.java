package com.example.classes;

public class ContaBancaria {

    private String numero;
    private double saldo;
    private Cliente titular;

    public ContaBancaria(String numero, double saldo, Cliente titular){
        this.setNumero(numero);
        this.setSaldo(saldo);
        this.setTitular(titular);
    }

    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }
    public double getSaldo() {
        return saldo;
    }
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public Cliente getTitular() {
        return titular;
    }
    public void setTitular(Cliente titular) {
        this.titular = titular;
    }

    public void depositar(double valor){
        this.setSaldo(this.getSaldo() + valor);
    }

    public double sacar(double valor){
        if(valor > this.saldo){
            throw new IllegalArgumentException("Não é possível fazer um saque maior que o seu saldo");
        }
        System.out.println("SALDO: " + this.getSaldo());
        return this.saldo = this.saldo - valor;
    }

    public void transferir(ContaBancaria contaDestino, Double valor){
        if(valor > this.getSaldo()){
            throw new IllegalArgumentException("Valor de transferência maior que o saldo");
        }
        this.saldo = this.saldo - valor;
        contaDestino.setSaldo(contaDestino.getSaldo() + valor);
        System.out.println("Valor de transferência enviado para " + contaDestino.getTitular().getNome() + " foi de: " + valor);
        System.out.println("Seu saldo atual é de: " + this.getSaldo());
    }

    
}
