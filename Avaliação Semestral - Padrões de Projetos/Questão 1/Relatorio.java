/**
 * Classe base abstrata para diferentes tipos de relatórios operacionais.
 * Define o fluxo padrão de preparação do relatório (Template Method),
 * enquanto delega os detalhes específicos às subclasses.
 */
public abstract class Relatorio {

    private final String titulo;

    protected Relatorio(String titulo) {
        this.titulo = titulo;
    }

    public final void preparar() {
        System.out.println("--------------------------------------------------");
        System.out.println("Gerando Relatório: " + titulo);
        System.out.println("--------------------------------------------------");

        carregarFontesDeDados();
        processarMetricas();
        formatarSaida();

        System.out.println("--------------------------------------------------");
        System.out.println();
    }

    protected abstract void carregarFontesDeDados();
    protected abstract void processarMetricas();
    protected abstract void formatarSaida();
}
