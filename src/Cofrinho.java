import java.util.ArrayList;

public class Cofrinho {
    private ArrayList<Moeda> moedas = new ArrayList<>();

    public void adicionar(Moeda m) {
        moedas.add(m);
    }

    public boolean remover(Moeda m) {
        return moedas.remove(m);
    }

    // Remoção por valor: mantém a simplicidade para o exercício,
    // mas possui limitação. No futuro, melhorar:
    // permitir ao usuário escolher qual moeda remover caso haja
    // mesmo valor em Real, Dólar e Euro.
    public boolean removerPorValor(double valor) {
        final double EPS = 0.0001;

        for (Moeda m : moedas) {
            if (Math.abs(m.getValor() - valor) < EPS) {
                moedas.remove(m);
                return true;
            }
        }
        return false;
    }

    public void listar() {
        if (moedas.isEmpty()) {
            System.out.println("📭 O cofrinho está vazio.");
            return;
        }

        System.out.println("\n🧾 LISTA DE MOEDAS:");
        for (Moeda m : moedas) {
            System.out.println(m.info());
        }
    }
}
