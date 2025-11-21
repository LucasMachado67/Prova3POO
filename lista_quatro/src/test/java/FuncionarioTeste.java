import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.exercicio.Classe.FaixaIrpf;
import com.exercicio.Classe.Funcionario;

public class FuncionarioTeste{
    

    @Test
    public void testCaso1(){

        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(850.0);

        FaixaIrpf faixaRecebida = func.identificarFaixaIrpf(func.getSalario());
        
        assertEquals(FaixaIrpf.PRIMEIRA, faixaRecebida);
    }

    @Test
    public void testCaso2(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(850.0);

        Double calculo = func.calcularIRPF(func.getSalario());
        
        assertEquals(0.0, calculo);
    }

    @Test
    public void testCaso3(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(2000.0);

        FaixaIrpf faixaRecebida = func.identificarFaixaIrpf(func.getSalario());
        
        assertEquals(FaixaIrpf.SEGUNDA, faixaRecebida);
    }

    @Test
    public void testCaso4(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(2000.0);

        Double calculo = func.calcularIRPF(func.getSalario());
        
        
        assertEquals(7.20, calculo, 0.01);
    }

    @Test
    public void testCaso5(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(2826.66);

        FaixaIrpf faixaRecebida = func.identificarFaixaIrpf(func.getSalario());
        
        assertEquals(FaixaIrpf.TERCEIRA, faixaRecebida);
    }

    @Test
    public void testCaso6(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(2826.66);

        Double calculo = func.calcularIRPF(func.getSalario());
        
        
        assertEquals(69.20, calculo, 0.01);
    }

    @Test
    public void testCaso7(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(3000.00);

        FaixaIrpf faixaRecebida = func.identificarFaixaIrpf(func.getSalario());
        
        assertEquals(FaixaIrpf.TERCEIRA, faixaRecebida);
    }

    @Test
    public void testCaso8(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(3000.00);

        Double calculo = func.calcularIRPF(func.getSalario());
        
        
        assertEquals(95.20, calculo, 0.01);
    }

    @Test
    public void testCaso9(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(4000.00);

        FaixaIrpf faixaRecebida = func.identificarFaixaIrpf(func.getSalario());
        
        assertEquals(FaixaIrpf.QUARTA, faixaRecebida);
    }
    //O calculo das faixas 4 e 5 não foram apresentadas
    @Test
    public void testCaso10(){
        Funcionario func = new Funcionario();
        func.setNome("Lucas");
        func.setSalario(4000.00);

        Double calculo = func.calcularIRPF(func.getSalario());
        
        
        assertEquals(263.87, calculo, 0.01);
    }

    @Test
    public void testCaso11(){
        Funcionario func = new Funcionario();
        func.setNome("  Lucas");
        
        assertThrows(IllegalArgumentException.class, () -> {
            func.setSalario(-100.0);
        });
        
    }
}