package com.example.atividade2.classes;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;

import com.example.atividade2.exceptions.ArquivoNaoTemTagMp3Exception;

public class ArquivoMp3 {

    private String nomeArquivo;
    private TagMp3 tagMp3;

    public ArquivoMp3(String nomeArquivo) throws IOException{
        setNomeArquivo(nomeArquivo);
        this.tagMp3 = extrairTagMp3ID3(nomeArquivo);
    }

    private TagMp3 extrairTagMp3ID3(String nomeArquivo) throws IOException{
        final int TAMANHO_TAG = 128;

        try(RandomAccessFile arquivo = new RandomAccessFile(nomeArquivo, "r")){

            long tamanhoArquivo = arquivo.length();
            if(tamanhoArquivo < TAMANHO_TAG){
                System.out.println("Erro: Arquivo muito pequeno para conter tag ID3v1.1.");
                throw new ArquivoNaoTemTagMp3Exception(nomeArquivo);
            }


            arquivo.seek(tamanhoArquivo - TAMANHO_TAG);

            byte[] buffer = new byte[TAMANHO_TAG];
            arquivo.readFully(buffer);
            
            String assinatura = new String(buffer, 0, 3, StandardCharsets.ISO_8859_1);
            if (!assinatura.equals("TAG")) {
                throw new ArquivoNaoTemTagMp3Exception(nomeArquivo + "Assinatura 'TAG' não encontrada nos 128 bytes finais.");
            }

            TagMp3 tag = new TagMp3();
            
            // 4. Parsear os dados
            
            // Título (Bytes 3 a 32, 30 bytes)
            tag.setTitulo(extrairString(buffer, 3, 30));
            
            // Artista (Bytes 33 a 62, 30 bytes)
            tag.setArtista(extrairString(buffer, 33, 30));
            
            // Álbum (Bytes 63 a 92, 30 bytes)
            tag.setAlbum(extrairString(buffer, 63, 30));
            
            // Ano (Bytes 93 a 96, 4 bytes)
            // Lendo como String e convertendo para int
            try {
                String anoStr = extrairString(buffer, 93, 4);
                tag.setAno(Integer.parseInt(anoStr));
            } catch (NumberFormatException e) {
                tag.setAno(0); // Ano inválido
            }

            if (buffer[125] == 0) { // Indica que é ID3v1.1
                 tag.setComentario(extrairString(buffer, 97, 28)); // Comentário tem 28 bytes
                 tag.setNumeroFaixa(buffer[126] & 0xFF); // Faixa (byte 126)
            } else {
                 tag.setComentario(extrairString(buffer, 97, 30)); // Comentário tem 30 bytes (v1.0)
                 tag.setNumeroFaixa(0); // Sem número de faixa
            }
            
            // Gênero (Byte 127, 1 byte)
            // O '& 0xFF' garante que o byte seja tratado como um inteiro positivo
            tag.setGenero(buffer[127] & 0xFF); 

            return tag;

        }
    }

    private String extrairString(byte[] buffer, int offset, int length) {
        // Assume-se ISO-8859-1 (Latin-1) que é o padrão para ID3v1
        String rawString = new String(buffer, offset, length, StandardCharsets.ISO_8859_1);
        
        // Remove quaisquer bytes nulos ('\0') e espaços em branco no final
        return rawString.trim().replace("\0", "");
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }
    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }
    public TagMp3 getTagMp3() {
        return tagMp3;
    }
    public void setTagMp3(TagMp3 tagMp3) {
        this.tagMp3 = tagMp3;
    }

}
