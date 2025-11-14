/**
 * Classe principal da aplicação.
 */
public class Aplicacao {

    public static void main(String[] args) {
        FabricaRelatorio diaria = new FabricaRelatorioDiario();
        FabricaRelatorio semanal = new FabricaRelatorioSemanal();

        diaria.gerar();
        semanal.gerar();
    }
}
