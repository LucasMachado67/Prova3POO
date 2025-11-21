package Testes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.classes.Cliente;
import com.example.classes.ContaEspecial;

public class TestExercicio1 {

    ContaEspecial ce; 
    Cliente cl;
    ContaEspecial ce2;
    
    @BeforeEach
    void setup(){
        cl = new Cliente("lucas", "Rua das palmeiras");
        ce = new ContaEspecial("121231321", 20, cl, 100);
        ce2 = new ContaEspecial("123123123123", 0, cl, 100);
    }


    @Test
    void testQuestao2Caso1(){
       
        double resultado = ce.sacar(50);  
        assertEquals(-30, resultado);
    }

    @Test
    void testQuestao2Caso2(){

        
        ce2.depositar(20);
        double resultado = ce2.sacar(120);  
        
        assertEquals(-100, resultado);
    }

    @Test
    void testQuestao2Caso3(){
        ce2.depositar(20);

        assertThrows(IllegalArgumentException.class, () -> ce.sacar(120.01));
    }
}
