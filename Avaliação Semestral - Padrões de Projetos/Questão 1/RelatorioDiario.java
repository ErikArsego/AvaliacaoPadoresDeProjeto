/**
 * Implementação concreta de um relatório operacional diário.
 */
public class RelatorioDiario extends Relatorio {

    public RelatorioDiario() {
        super("Relatório Operacional Diário");
    }

    @Override
    protected void carregarFontesDeDados() {
        System.out.println("[Diário] Coletando dados das operações do dia...");
    }

    @Override
    protected void processarMetricas() {
        System.out.println("[Diário] Processando métricas diárias...");
    }

    @Override
    protected void formatarSaida() {
        System.out.println("[Diário] Formatando relatório diário...");
    }
}
