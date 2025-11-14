/**
 * Fábrica concreta para relatórios diários.
 */
public class FabricaRelatorioDiario extends FabricaRelatorio {

    @Override
    protected Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}
