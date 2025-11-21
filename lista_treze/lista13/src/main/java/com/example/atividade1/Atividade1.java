package com.example.atividade1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Atividade1 {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner scan = new Scanner(System.in);

        String path = "";
        long tamanhoTotalBytes = 0;

        System.out.println("Digite o caminho");
        path = scan.nextLine();
        File file = new File(path);
        try{
            tamanhoTotalBytes = calcularTamanhoDiretorio(file);
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }

        System.out.println("O tamanho total do arquivo é de: " + (tamanhoTotalBytes / (1024 * 1024)) + " MB");
        System.out.println("PROVA REAL: " + file.getTotalSpace());
        scan.close();
    }
    public static long calcularTamanhoDiretorio(File arquivo) throws FileNotFoundException{
        long tamanhoTotal = 0;

        if(!arquivo.exists()){
            throw new FileNotFoundException();
        }

        File[] archives = arquivo.listFiles();

        if(archives != null){
            for (File archive: archives){
                if(archive.isFile()){
                    tamanhoTotal += archive.length();
                }else if(archive.isDirectory()){
                    tamanhoTotal += calcularTamanhoDiretorio(archive);
                }
            }
        }

        return tamanhoTotal;
    }
}


