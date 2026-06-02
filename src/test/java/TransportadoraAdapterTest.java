import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Testes do Padrão Adapter - Sistema de Logística")
public class TransportadoraAdapterTest {

    private LogisticaAntigaAdaptee sistemaLegado;
    private TransportadoraTarget adaptador;

    @BeforeEach
    public void setUp() {
        this.sistemaLegado = new LogisticaAntigaAdaptee();
        this.adaptador = new LogisticaAntigaAdapter(sistemaLegado);
    }

    @Test
    @DisplayName("Deve converter com sucesso o envio de encomenda e retornar o código esperado")
    public void deveEnviarEncomendaERetornarCodigoInteiro() {
        double pesoKg = 3.5;
        String enderecoCompleto = "Av. Principal, 123 - Juiz de Fora";
        int codigoEsperado = 98745;

        int codigoRetornado = adaptador.enviarEncomenda(pesoKg, enderecoCompleto);

        assertEquals(codigoEsperado, codigoRetornado, "O código de rastreio deveria ter sido convertido de String para int corretamente.");
        assertTrue(codigoRetornado > 0, "O código de rastreio deve ser um número positivo.");
    }

    @Test
    @DisplayName("Deve garantir que o adaptador implementa a interface correta para o cliente")
    public void deveGarantirCompatibilidadeDeTipo() {
        assertTrue(adaptador instanceof TransportadoraTarget, "O Adapter deve implementar a interface Target esperada pelo cliente.");
    }
}