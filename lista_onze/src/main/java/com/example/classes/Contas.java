package com.example.classes;

import java.util.ArrayList;
import java.util.List;

import com.example.intefaces.Pagavel;

public class Contas {
    
    private List<Pagavel> contas = new ArrayList<>();

    public double calcularTotalContas(){
        this.getContas();
        double totalAPagar = 0;
        for (Pagavel p : contas) {
            totalAPagar += p.calcularValorPagar();
        }
        return totalAPagar;
    }
    
    public void incluirConta(Pagavel conta){
        this.contas.add(conta);
    }
    public List<Pagavel> getContas() {
        return contas;
    }

    public void setContas(List<Pagavel> contas) {
        this.contas = contas;
    }
}
