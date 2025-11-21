import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.exercicio.classes.Bairro;
import com.exercicio.classes.Finalidade;
import com.exercicio.classes.Imovel;

public class ImovelTeste {

    private Bairro b1;
    private Bairro b2;
    private Bairro b3;

    @BeforeEach
    public void setup(){
        b1 = new Bairro();
        b2 = new Bairro();
        b3 = new Bairro();


        b1.setNome("Jardim Europa");
        b1.setCoeficienteIptu(2.5);
        b2.setNome("Osasco");
        b2.setCoeficienteIptu(0.5);
        b3.setNome("Progresso");
        b3.setCoeficienteIptu(1.0);
    }

    @Test
    public void caso1(){
        Imovel imovel = new Imovel();

        assertThrows(IllegalArgumentException.class, () -> {
            imovel.setArea(-10);
        });
    }
    @Test
    public void caso2(){
        
        Imovel imovel = new Imovel();
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.RESIDENCIAL);

        assertThrows(IllegalArgumentException.class, () -> {
            imovel.calcularIPTU(imovel);
        });
        
    }

    @Test
    public void caso3(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(320);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");

        assertThrows(IllegalArgumentException.class, () -> {
            imovel.calcularIPTU(imovel);
        });
        
    }

    @Test
    public void caso4(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(320);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.RESIDENCIAL);

        assertThrows(IllegalArgumentException.class, () -> {
            imovel.calcularIPTU(imovel);
        });
        
    }

     @Test
    public void caso5(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(400);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.RESIDENCIAL);

        Double valorEsperado = 400.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel));
        
    }

    @Test
    public void caso6(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(80);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.COMERCIAL);

        Double valorEsperado = 500.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel));
        
    }

    @Test
    public void caso7(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(250);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.COMERCIAL);

        Double valorEsperado = 1000.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel));
        
    }

    @Test
    public void caso8(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(500);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.COMERCIAL);

        Double valorEsperado = 1275.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel));
        
    }

    @Test
    public void caso9(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(2000);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.INDUSTRIAL);

        Double valorEsperado = 1000.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel));
        
    }

    @Test
    public void caso10(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(3000);
        imovel.setBairro(b3);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.INDUSTRIAL);

        Double valorEsperado = 1650.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel), 0.0000001);
        
    }
    @Test
    public void caso11(){
        
        Imovel imovel = new Imovel();
        imovel.setArea(500);
        imovel.setBairro(b1);
        imovel.setEndereco("Rua jordão 854");
        imovel.setFinalidade(Finalidade.RESIDENCIAL);

        Double valorEsperado = 1250.0;
        assertEquals(valorEsperado, imovel.calcularIPTU(imovel), 0.0000001);
        
    }
}
