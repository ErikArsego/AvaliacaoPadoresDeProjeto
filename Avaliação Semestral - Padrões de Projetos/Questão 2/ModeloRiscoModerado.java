public class ModeloRiscoModerado implements EstrategiaRisco {

    @Override
    public double calcularRisco(Cliente cliente) {
        double risco = 0.5;

        if (cliente.getPatrimonio() > 100000) risco += 0.1;
        if (cliente.getIdade() >= 30 && cliente.getIdade() <= 55) risco += 0.05;

        System.out.println("Modelo moderado aplicado para: " + cliente.getNome());
        System.out.println("Risco: " + risco);

        return risco;
    }
}
