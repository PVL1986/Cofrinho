package empresa;

public class Euro extends Moeda {
    public Euro(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReais() {
        return valor * 7.0; //  1 euro = 7 reais
    }

    @Override
    public String toString() {
        return "Euro - " + super.toString();
    }
}
