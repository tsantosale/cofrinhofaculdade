public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor;
    }

    @Override
    public String info() {
        return "💰 REAL - R$ " + valor;
    }
}
