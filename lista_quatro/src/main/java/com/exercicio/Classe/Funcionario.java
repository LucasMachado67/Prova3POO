package com.exercicio.Classe;

public class Funcionario {

    private String nome;
    private Double salario;

    public double calcularIRPF(double salario){

        double saldoPagar = 0;
        double limiteFaixa2 = 2826.65;
        double limiteFaixa3 = 3751.05;
        double limiteFaixa4 = 4664.68;

        //primeira faixa
        if(salario <= 1903.98){
            return saldoPagar;
        }else{
            if(salario >= 1903.99 && salario <= 2826.65){
                saldoPagar += ((salario - 1903.99) * 7.5) / 100;
                
            }
            if(salario >= 2826.66 && salario <= 3751.05){
                saldoPagar += ((2826.65 - 1903.99) * 7.5) / 100;
                saldoPagar += ((salario - limiteFaixa2) * 15) / 100;
                
            }

            if(salario >= 3751.06 && salario <= 4664.68){
                saldoPagar += ((2826.65 - 1903.99) * 7.5) / 100;
                saldoPagar += ((salario - limiteFaixa2) * 15) / 100;
                saldoPagar += ((salario - limiteFaixa3) * 22) / 100;
            }

            if(salario >= 4664.69){
                saldoPagar += ((2826.65 - 1903.99) * 7.5) / 100;
                saldoPagar += ((salario - limiteFaixa2) * 15) / 100;
                saldoPagar += ((salario - limiteFaixa3) * 22) / 100;
                saldoPagar += ((salario - limiteFaixa4) * 25) / 100;
            }

            return saldoPagar;
        }
    }

    public FaixaIrpf identificarFaixaIrpf(Double salario){
        if(salario <= 1903.98){
            return FaixaIrpf.PRIMEIRA; 
        }else if(salario >= 1903.99 && salario <= 2826.65){
            return FaixaIrpf.SEGUNDA; 
        }else if(salario >= 2826.66 && salario <= 3751.05){
            return FaixaIrpf.TERCEIRA; 
        }else if(salario >= 3751.06 && salario <= 4664.68){
            return FaixaIrpf.QUARTA; 
        }else{
            return FaixaIrpf.QUINTA; 
        }
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setSalario(Double salario){
        if(salario < 0){
            throw new IllegalArgumentException("Salário não pode ser negativo");
        }
        this.salario = salario;
    }

    public String getNome(){
        return this.nome;
    }

    public Double getSalario(){
        return this.salario;
    }
}
