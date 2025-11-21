package com.exercicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.exercicio.Classe.Funcionario;

public class Main {
    public static void main(String[] args) throws Exception {
        
        Scanner scan = new Scanner(System.in);

        Funcionario f1 = new Funcionario();
        Funcionario f2= new Funcionario();
        Funcionario f3 = new Funcionario();
        Funcionario f4 = new Funcionario();
        Funcionario f5 = new Funcionario();

        List<Funcionario> lista = new ArrayList<>();
        lista.add(f1);
        lista.add(f2);
        lista.add(f3);
        lista.add(f4);
        lista.add(f5);

        for(int i = 0; i < lista.size(); i++){
            System.out.println("Digite o nome do funcionário número " + (i+1));
            lista.get(i).setNome(scan.next());
            System.out.println("Digite o salário do funcionário número " + (i+1));
            lista.get(i).setSalario(scan.nextDouble());
        }

        for(int i = 0; i < lista.size(); i++){
            System.out.println("Nome: " + lista.get(i).getNome());
            System.out.println("Salário: " + lista.get(i).getSalario());
            System.out.println("IRPF: " + lista.get(i).calcularIRPF(lista.get(i).getSalario()));
            System.out.println("Faixa Salarial: " + lista.get(i).identificarFaixaIrpf(lista.get(i).getSalario()));
            System.out.println("-----------------------------------------------------");
        }
        
        scan.close();
    }
}
