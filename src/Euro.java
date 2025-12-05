public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor * 6.0;
    }

    @Override
    public String info() {
        return "💶 EURO - € " + valor + " | (≈ R$ " + converterParaReal() + ")";
    }
}
