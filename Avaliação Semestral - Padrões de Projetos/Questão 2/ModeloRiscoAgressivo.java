public class ModeloRiscoAgressivo implements EstrategiaRisco {

    @Override
    public double calcularRisco(Cliente cliente) {
        double risco = 0.8;

        if (cliente.getExperiencia() >= 5) risco += 0.1;
        if (cliente.getIdade() < 35) risco += 0.1;

        System.out.println("Modelo agressivo aplicado para: " + cliente.getNome());
        System.out.println("Risco: " + risco);

        return risco;
    }
}
