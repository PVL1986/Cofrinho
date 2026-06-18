package empresa;

public abstract class Moeda {
    protected double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public abstract double converterParaReais();

    @Override
    public String toString() {
        return String.format("Valor: %.2f", valor);
    }
}
