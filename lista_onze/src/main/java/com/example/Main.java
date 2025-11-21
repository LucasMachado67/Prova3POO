package com.example;

import com.example.classes.ContaAgua;
import com.example.classes.Contas;
import com.example.classes.MensalidadeEnsino;
import com.example.classes.PrevidenciaPrivada;
import com.example.intefaces.Pagavel;

public class Main {
    public static void main(String[] args) {
        
        
        Pagavel conta1 = new ContaAgua(30, 10);
        Pagavel conta2 = new MensalidadeEnsino(50, 10);
        Pagavel conta3 = new PrevidenciaPrivada(50, 10);

        Contas contaCorrente = new Contas();
        contaCorrente.incluirConta(conta1);
        contaCorrente.incluirConta(conta2);
        contaCorrente.incluirConta(conta3);
        System.out.println("O total de contas a pagar é de: " + contaCorrente.calcularTotalContas());

    }
}