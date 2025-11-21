package com.br;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {

        String caminhoCsv = "C:\\Users\\lucas.edson\\Downloads\\L14_municipios.csv";
        String linha; 
        String nomeCidadeMenor = "";
        String nomeCidadeMaior = "";
        int menorPopulacao = Integer.MAX_VALUE;
        int maiorPopulacao = Integer.MIN_VALUE;

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoCsv, StandardCharsets.UTF_8))) {

            // Lê e ignora a primeira linha (cabeçalho)
            String cabecalho = br.readLine();

            while ((linha = br.readLine()) != null) {
                // Divide pelos ponto e vírgula
                String[] dados = linha.split(";");

                // Ajuste conforme o arquivo: supondo colunas: Código;Nome;Estado;População
                if (dados.length < 4) continue; // segurança caso haja linha incompleta

                String nomeCidade = dados[1].trim();   // Nome da cidade
                int populacao = Integer.parseInt(dados[3].trim()); // População

                // Verifica menor população
                if (populacao < menorPopulacao) {
                    menorPopulacao = populacao;
                    nomeCidadeMenor = nomeCidade;
                }

                // Verifica maior população
                if (populacao > maiorPopulacao) {
                    maiorPopulacao = populacao;
                    nomeCidadeMaior = nomeCidade;
                }
            }

            System.out.println("Cidade com menor população: " + nomeCidadeMenor + " (" + menorPopulacao + " habitantes)");
            System.out.println("Cidade com maior população: " + nomeCidadeMaior + " (" + maiorPopulacao + " habitantes)");

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro ao converter valor de população.");
        }
    }
}