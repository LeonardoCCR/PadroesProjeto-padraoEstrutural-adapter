// Adapta a interface e converte o retorno de String para int
public class LogisticaAntigaAdapter implements TransportadoraTarget {
        private final LogisticaAntigaAdaptee logisticaAntiga;

    public LogisticaAntigaAdapter(LogisticaAntigaAdaptee logisticaAntiga) {
        this.logisticaAntiga = logisticaAntiga;
    }

    @Override
    public int enviarEncomenda(double pesoKg, String enderecoDestino) {

        int pesoGramas = (int) (pesoKg * 1000);
        String rua = "Av. Principal";
        int numero = 123;
        String cidade = "Juiz de Fora";

        String resultadoLegado = this.logisticaAntiga.despacharPacote(pesoGramas, rua, numero, cidade);

        int codigoRastreio = Integer.parseInt(resultadoLegado.replaceAll("[^0-9]", ""));
        //a mudança principal é que em vez de string retorna um int gerado pela string do retorno do método despacharPacote
        return codigoRastreio;
    }
}