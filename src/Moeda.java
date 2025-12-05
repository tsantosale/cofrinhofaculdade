// Classe abstrata base. Aqui ocorre polimorfismo:
// cada tipo de moeda (Real, Dolar, Euro) implementa seus próprios
// métodos converterParaReal() e info(), permitindo comportamentos diferentes
// para o mesmo "tipo geral" Moeda.
public abstract class Moeda {
    protected double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public abstract double converterParaReal();
    public abstract String info(); // Descrição personalizada de cada moeda
}
