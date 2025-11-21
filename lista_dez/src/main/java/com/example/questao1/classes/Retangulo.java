package com.example.questao1.classes;

public class Retangulo extends Figura {

    private int largura;
    private int altura;

    public Retangulo(int largura, int altura){
        setLargura(largura);
        setAltura(altura);
    }

    @Override
    public double calcularArea(){
        System.out.println("A área do retângulo foi de: ");
        return this.altura * this.largura;
    }

    public int getLargura() {
        return largura;
    }
    public void setLargura(int largura) {
        this.largura = largura;
    }
    public int getAltura() {
        return altura;
    }
    public void setAltura(int altura) {
        this.altura = altura;
    }

}
