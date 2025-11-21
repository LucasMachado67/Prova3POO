package com.example.questao2.classes;

import java.util.ArrayList;

public class Vendedor extends Funcionario{

    private double percentualComissao;
    private ArrayList<Venda> vendas;



    public Vendedor(String nome, double salarioBase,double percentualComissao ) {
        super(nome, salarioBase);
        setPercentualComissao(percentualComissao);
        this.vendas = new ArrayList<>();
    }
    public void incluirVendas(Venda v){
        this.vendas.add(v);
    }
    @Override
    public double calcularSalario(){
        double total = 0;
        for (Venda v : vendas) {
            total += v.getValor();
        }
        return this.getSalarioBase() + ((total * getPercentualComissao())/ 100);
    }

    public double getPercentualComissao() {
        return percentualComissao;
    }

    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }
    public ArrayList<Venda> getVendas(){
        return this.vendas;
    }

}
