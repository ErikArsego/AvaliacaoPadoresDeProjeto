/**
 * Fábrica concreta para relatórios semanais.
 */
public class FabricaRelatorioSemanal extends FabricaRelatorio {

    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}
