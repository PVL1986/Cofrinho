package empresa;

public class Real extends Moeda {
    public Real(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReais() {
        return valor; // 1 real vale o valor de real
    }

    @Override
    public String toString() {
        return "Real - " + super.toString();
    }
}
