package com.example.atividade2;

import java.io.File;
import java.io.IOException;

import com.example.atividade2.classes.ArquivoMp3;
import com.example.atividade2.classes.TagMp3;
import com.example.atividade2.exceptions.ArgumentoNaoEhArquivoException;
import com.example.atividade2.exceptions.ArquivoNaoTemTagMp3Exception;

public class Atividade2 {

    public static void main(String[] args) throws IOException{
        
        final String NOME_ARQUIVO = "C:\\Projetos\\lista_treze\\tagmp3_tagmp3_teste.mp3";

        File arquivo = new File(NOME_ARQUIVO);
        if(!arquivo.exists()){
            System.err.println("❌ ERRO: O arquivo MP3 não foi encontrado no caminho especificado:");
            System.err.println("Verifique se o caminho '" + NOME_ARQUIVO + "' está correto.");
            return;
        }else if(arquivo.isDirectory()){
            throw new ArgumentoNaoEhArquivoException(NOME_ARQUIVO);
        }

        try{
            System.out.println("Iniciando a leitura da tag do arquivo: " + NOME_ARQUIVO);

            ArquivoMp3 mp3 = new ArquivoMp3(NOME_ARQUIVO);

            TagMp3 tag = mp3.getTagMp3();

            System.out.println("\n✅ Leitura da Tag ID3v1.1 Concluída!");
            System.out.println("------------------------------------------");
            
            // Usamos o método toString que adicionamos na classe TagMp3
            System.out.println(tag.toString());
            
            System.out.println("------------------------------------------");

        }catch(ArquivoNaoTemTagMp3Exception e){
            e.printStackTrace();
        }
    }
}
