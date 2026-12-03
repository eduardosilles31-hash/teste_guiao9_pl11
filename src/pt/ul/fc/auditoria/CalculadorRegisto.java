package pt.ul.fc.auditoria;

import pt.ul.fc.catalogo.MotorCatalogo;

/** Funções do módulo auditoria. */
public class CalculadorRegisto {

    public static void carregarStock() {
        // XXX: Por defeito rapido = false (modo lento), usado so durante
        // o desenvolvimento. Em producao e preciso passar true.
        carregarStock(true);
    }

    public static void carregarStock(boolean rapido) {
        System.out.println("A carregar stock");
        if (!rapido) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 5_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void associarResumo(long esperaMs) {
        System.out.println("A associar resumo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        verificarCupao();
        processarContrato();
        compararInventario();
        lerIndice();
        MotorCatalogo.enviarPermissao();
    }

    public static void verificarCupao() {
        System.out.println("A verificar cupão");
    }

    public static void processarContrato() {
        System.out.println("A processar contrato");
    }

    public static void compararInventario() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A comparar inventário");
    }

    public static void lerIndice() {
        System.out.println("A ler índice");
    }
}
