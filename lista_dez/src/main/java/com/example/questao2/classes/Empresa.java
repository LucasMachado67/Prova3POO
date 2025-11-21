package com.example.questao2.classes;

import java.util.ArrayList;

public class Empresa {
    
    private String nome;
    private ArrayList<Funcionario> funcionarios;
    
    public Empresa(String nome){
        setNome(nome);
        this.funcionarios = new ArrayList<>();
    }

    public void incluirFuncionario(Funcionario f){
        funcionarios.add(f);
    }
    public void removerFuncionario(Funcionario f){
        funcionarios.remove(f);
    }
    public double calcularCustosalarios(){
        double total = 0;
        for (Funcionario f : funcionarios) {
            total += f.calcularSalario();
        }
        return total;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public ArrayList<Funcionario> getFuncionarios(){
        return this.funcionarios;
    }
}
