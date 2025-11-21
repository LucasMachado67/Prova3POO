package com.teste;

import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PdfDuracao {

    public static int getPageCount(String pdfPath) throws Exception {

        // Abre o arquivo binário
        RandomAccessFile raf = new RandomAccessFile(pdfPath, "r");

        // Lê todo o conteúdo em bytes
        byte[] buffer = new byte[(int) raf.length()];
        raf.readFully(buffer);
        raf.close();

        // Converte bytes para String mantendo 1:1 (ISO-8859-1 preserva os bytes)
        String content = new String(buffer, StandardCharsets.ISO_8859_1);

        // Expressão para capturar valores como "/Count 22"
        Pattern pattern = Pattern.compile("/Count\\s+(\\d+)");
        Matcher matcher = pattern.matcher(content);

        int maxCount = -1;

        // Procura TODAS as ocorrências de "/Count"
        while (matcher.find()) {
            int count = Integer.parseInt(matcher.group(1));
            if (count > maxCount) {
                maxCount = count;
            }
        }

        if (maxCount == -1) {
            throw new Exception("Nenhuma tag /Count encontrada no PDF.");
        }

        return maxCount;
    }

    public static void main(String[] args) {
        try {
            String caminho = "C:\\Users\\lucas.edson\\Downloads\\20 - Herança (parte 2) (1).pdf";

            int paginas = getPageCount(caminho);

            System.out.println("Número de páginas do PDF: " + paginas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
