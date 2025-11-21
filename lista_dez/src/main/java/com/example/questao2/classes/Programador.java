package com.example.questao2.classes;

import java.util.ArrayList;

public class Programador extends Funcionario{

    private ArrayList<String> linguagens;

    public Programador(String nome, double salarioBase) {
        super(nome, salarioBase);
        this.linguagens = new ArrayList<>();
    }
    public void incluirLinguagem(String nomeLinguagem){
        linguagens.add(nomeLinguagem);
    }   
    public void removerLinguagem(String nomeLinguagem){
        linguagens.remove(nomeLinguagem);
    }

    @Override
    public double calcularSalario(){
        boolean temJava = false;
        double total = 0;
        for (String l : linguagens) {
            if(l.equals("Java")){
                temJava = true;
            }
        }

        if(temJava == true){
            total = this.getSalarioBase() * 1.20;
            return total;
        }else{
            total = this.getSalarioBase();
            return total;
        }
        
    }

    public ArrayList<String> getLinguagens(){
        return this.linguagens;
    }


    
}
