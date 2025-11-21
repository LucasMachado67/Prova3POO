package com.example;

import com.example.questao2.classes.Empresa;
import com.example.questao2.classes.Funcionario;
import com.example.questao2.classes.Programador;
import com.example.questao2.classes.Venda;
import com.example.questao2.classes.Vendedor;

// import com.example.questao1.classes.Circulo;
// import com.example.questao1.classes.Retangulo;
// import com.example.questao1.classes.Triangulo;

public class Main {
    public static void main(String[] args) {
        
        // Retangulo retangulo = new Retangulo(10, 9);
        // System.out.println(retangulo.calcularArea());
        // Triangulo tri = new Triangulo(10, 8, 9);
        // System.out.println(tri.calcularArea());

        // Circulo cr = new Circulo(25);
        // System.out.println(cr.calcularArea());

        Empresa empresa = new Empresa("Inova");

        //Configurando o vendedor 1
        Venda vendedor1Vendas = new Venda(200);
        Venda vendedor1Vendas2 = new Venda(100);
        Vendedor vendedor1 = new Vendedor("Luiz", 1000,10);
        vendedor1.incluirVendas(vendedor1Vendas);
        vendedor1.incluirVendas(vendedor1Vendas2);

        Vendedor vendedor2 = new Vendedor("Paula", 1200,7);
        Venda vendedor2Vendas1 = new Venda(500);
        Venda vendedor2Vendas2 = new Venda(350);
        Venda vendedor2Vendas3 = new Venda(280);
        vendedor2.incluirVendas(vendedor2Vendas1);
        vendedor2.incluirVendas(vendedor2Vendas2);
        vendedor2.incluirVendas(vendedor2Vendas3);

        //Programadores
        Programador programador = new Programador("Julio", 1000);
        programador.incluirLinguagem("C");
        programador.incluirLinguagem("Java");
        Programador programador2 = new Programador("Ana", 1000);
        programador2.incluirLinguagem("Java");
        programador2.incluirLinguagem("C#");
        Programador programador3 = new Programador("Anderson", 1200);
        programador3.incluirLinguagem("Phyton");

        //Demais Funcionários
        Funcionario funcionario1 = new Funcionario("José", 1000);
        Funcionario funcionario2 = new Funcionario("Maria", 1400);

        //Incluindo os funcionários na empresa;

        empresa.incluirFuncionario(vendedor1);
        empresa.incluirFuncionario(vendedor2);
        empresa.incluirFuncionario(programador);
        empresa.incluirFuncionario(programador2);
        empresa.incluirFuncionario(programador3);
        empresa.incluirFuncionario(funcionario1);
        empresa.incluirFuncionario(funcionario2);

        System.out.println("");
        System.out.println("Total de gasto com salário");
        System.out.println(empresa.calcularCustosalarios());
        System.out.println("");
        System.out.println("Informações dos funcionários");
        for (Funcionario f : empresa.getFuncionarios()) {
            System.out.println("Nome: " + f.getNome() +
                                ", Salário: " + f.calcularSalario());
        }
        System.out.println("");
        System.out.println("Listando os vendedores");
        for (Funcionario f : empresa.getFuncionarios()) {
            if (f instanceof Vendedor) {
                Vendedor vendedor = (Vendedor) f;
                System.out.println("Nome: " + vendedor.getNome() +
                ", Comissão: " + vendedor.getPercentualComissao());
            }
        }
        System.out.println("");
        System.out.println("Listando os programadores");
        for(Funcionario f : empresa.getFuncionarios()){
            if(f instanceof Programador){
                Programador pr = (Programador) f;
                System.out.println("Nome: " + pr.getNome() +
                                ", Linguagens: " + pr.getLinguagens());
            }
        }

    }
}