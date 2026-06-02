import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Client {

    @Test
    public void deveEnviarEncomendaERetornarCodigoInteiro() {

        LogisticaAntigaAdaptee sistemaLegado = new LogisticaAntigaAdaptee();


        TransportadoraTarget transportadora = new LogisticaAntigaAdapter(sistemaLegado);


        int codigoRetornado = transportadora.enviarEncomenda(2.5, "Av. Principal, 123 - Juiz de Fora");


        assertEquals(98745, codigoRetornado);
        assertTrue(codigoRetornado > 0);
    }
}
