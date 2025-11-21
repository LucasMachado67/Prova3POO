package Testes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.example.classes.Cliente;
import com.example.classes.ContaBancaria;

public class TesteQuestao3 {


    @Test
    void testeQuestao3caso1(){
        Cliente cl = new Cliente("Lucas", "Rua das Palmeiras");
        ContaBancaria cb = new ContaBancaria("123123123", 0, cl);

        cb.depositar(1000);
        assertEquals(1000, cb.getSaldo());
        cb.sacar(250);
        assertEquals(750, cb.getSaldo());

        assertEquals(2, cb.getMovimentos().size());
    }
}
