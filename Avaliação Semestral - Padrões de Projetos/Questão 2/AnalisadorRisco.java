public class AnalisadorRisco {

    private EstrategiaRisco estrategia;

    public AnalisadorRisco(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public void definirEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public double analisar(Cliente cliente) {
        return estrategia.calcularRisco(cliente);
    }
}
