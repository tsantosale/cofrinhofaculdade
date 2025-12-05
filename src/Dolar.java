public class Dolar extends Moeda {

    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor * 5.0;
    }

    @Override
    public String info() {
        // Esta exibição ajuda o usuário a lembrar o que depositou:
        // mostramos o valor original e o valor convertido.
        return "💵 DÓLAR - US$ " + valor + " | (≈ R$ " + converterParaReal() + ")";
    }
}
