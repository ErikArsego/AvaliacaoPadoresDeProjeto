public class Aplicacao {

    public static void main(String[] args) {

        Cliente c1 = new Cliente("Ana", 80000, 28, 3);
        Cliente c2 = new Cliente("Carlos", 250000, 52, 10);

        AnalisadorRisco analisador = new AnalisadorRisco(new ModeloRiscoConservador());

        System.out.println("----- Cliente 1 -----");
        analisador.definirEstrategia(new ModeloRiscoAgressivo());
        analisador.analisar(c1);

        System.out.println();

        System.out.println("----- Cliente 2 -----");
        analisador.definirEstrategia(new ModeloRiscoModerado());
        analisador.analisar(c2);

        System.out.println();

        System.out.println("----- Cliente 2 (conservador) -----");
        analisador.definirEstrategia(new ModeloRiscoConservador());
        analisador.analisar(c2);
    }
}
