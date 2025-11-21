package com.exercicio;


public class Ponto {
    int x;

    int dobrar(int valor){
        p.x = valor * 2;
        return p.x;
    }
}
public class Main {

    public static void main(String[] args) {
        
        Ponto p = new Ponto();

        p.dobrar(10);
        System.out.println(p.x);
    }
    
}
