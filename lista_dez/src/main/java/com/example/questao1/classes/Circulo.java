package com.example.questao1.classes;

public class Circulo extends Figura{

    private int raio;

    public Circulo(int raio){
        setRaio(raio);
    }
    @Override
    public double calcularArea(){
        double pi = 3.14;
        System.out.println("A área do cículo foi de: ");
        return pi * (raio * raio);
    }

    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
    }
}
