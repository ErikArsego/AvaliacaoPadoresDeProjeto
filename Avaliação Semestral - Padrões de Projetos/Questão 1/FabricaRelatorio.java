/**
 * Classe abstrata responsável pela criação dos relatórios.
 * Aplica o padrão Factory Method.
 */
public abstract class FabricaRelatorio {

    protected abstract Relatorio criarRelatorio();

    public void gerar() {
        Relatorio relatorio = criarRelatorio();
        relatorio.preparar();
    }
}
