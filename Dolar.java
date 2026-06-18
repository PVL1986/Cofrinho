package empresa;

public class Dolar extends Moeda {
    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReais() {
        return valor * 6.0; //  1 dolar = 6 reais
    }

    @Override
    public String toString() {
        return "Dólar - " + super.toString();
    }
}
