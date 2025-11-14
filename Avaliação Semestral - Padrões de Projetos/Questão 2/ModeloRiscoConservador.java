public class ModeloRiscoConservador implements EstrategiaRisco {

    @Override
    public double calcularRisco(Cliente cliente) {
        double risco = 0.2;

        if (cliente.getIdade() > 55) risco -= 0.05;
        if (cliente.getPatrimonio() > 200000) risco -= 0.05;

        if (risco < 0) risco = 0;

        System.out.println("Modelo conservador aplicado para: " + cliente.getNome());
        System.out.println("Risco: " + risco);

        return risco;
    }
}
