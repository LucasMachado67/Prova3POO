package com.exercicio.classes;

public class Bairro {

    private String nome;
    private Double coeficienteIptu;

    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Double getCoeficienteIptu() {
        return coeficienteIptu;
    }
    public void setCoeficienteIptu(Double coeficienteIptu) {
        if(coeficienteIptu <= 0){
            throw new IllegalArgumentException("Não pode ter coeficiente menor que 0");
        }
        this.coeficienteIptu = coeficienteIptu;
    }

    
}
