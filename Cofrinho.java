package empresa;

import java.util.ArrayList;

public class Cofrinho {
    private ArrayList<Moeda> moedas;

    public Cofrinho() {
        this.moedas = new ArrayList<>();
    }

    public void adicionarMoeda(Moeda moeda) {
        moedas.add(moeda);
    }

    public void removerMoeda(Moeda moeda) {
        moedas.remove(moeda);
    }

    public void listarMoedas() {
        if (moedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }
        System.out.println("Moedas no cofrinho:");
        for (Moeda moeda : moedas) {
            System.out.println(moeda);
        }
    }

    public double calcularTotalEmReais() {
        double total = 0;
        for (Moeda moeda : moedas) {
            total += moeda.converterParaReais();
        }
        return total;
    }

    public ArrayList<Moeda> getMoedas() {
        return moedas;
    }
}
