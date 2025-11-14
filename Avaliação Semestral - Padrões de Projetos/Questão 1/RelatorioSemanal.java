/**
 * Implementação concreta de um relatório operacional semanal.
 */
public class RelatorioSemanal extends Relatorio {

    public RelatorioSemanal() {
        super("Relatório Operacional Semanal");
    }

    @Override
    protected void carregarFontesDeDados() {
        System.out.println("[Semanal] Coletando dados da última semana...");
    }

    @Override
    protected void processarMetricas() {
        System.out.println("[Semanal] Processando métricas semanais...");
    }

    @Override
    protected void formatarSaida() {
        System.out.println("[Semanal] Formatando relatório semanal...");
    }
}
