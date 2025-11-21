package com.example.classes;

import java.util.ArrayList;

import com.example.enums.TipoMovimento;

public class ContaBancaria {

    private String numero;
    private double saldo;
    private Cliente titular;
    private ArrayList<Movimento> movimentos = new ArrayList<>();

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

    protected void incluirMovimento(Movimento m){
        this.movimentos.add(m);
    }

    public void depositar(double valor){
        this.setSaldo(this.getSaldo() + valor);
        Movimento m = new Movimento(valor, TipoMovimento.CREDITO);
        this.incluirMovimento(m);
    }

    public double sacar(double valor){
        if(valor > this.saldo){
            throw new IllegalArgumentException("Não é possível fazer um saque maior que o seu saldo");
        }

        System.out.println("SALDO: " + this.getSaldo());
        Movimento m = new Movimento(valor, TipoMovimento.DEBITO);
        this.incluirMovimento(m);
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



    public ArrayList<Movimento> getMovimentos() {
        return movimentos;
    }

}
