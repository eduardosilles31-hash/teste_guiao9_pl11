package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorFatura {

    public static void agruparFornecedor() {
        System.out.println("A agrupar fornecedor");
    }

    public static void prepararLote() {
        System.out.println("A preparar lote");
        sincronizarCache();
    }

    public static void sincronizarCache() {
        System.out.println("A sincronizar cache");
        // Chamada sem argumentos = modo lento. Se ninguem mudar isto, o
        // programa fica muito lento
        CalculadorRegisto.carregarStock(true);
    }
}
