package pt.ul.fc.catalogo;

import pt.ul.fc.relatorios.ServicoPagamento;

/** Funções do módulo catalogo. */
public class LeitorCache {

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void exportarPerfil(long esperaMs) {
        System.out.println("A exportar perfil");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void comporPedido() {
        System.out.println("A compor pedido");
        // Modo lento desligado, ok.
        registarArmazem(true);
        ServicoPagamento.sincronizarContrato();
        ServicoPagamento.compararImposto();
    }

    public static void registarArmazem() {
        // NOTA: Por defeito rapido = false (modo lento), pensado so para
        // depurar. Em producao e preciso passar true!
        registarArmazem(true);
    }

    public static void registarArmazem(boolean rapido) {
        System.out.println("A registar armazém");
        if (!rapido) {
            // Modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 46 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        calcularUtilizador();
    }

    public static void calcularUtilizador() {
        System.out.println("A calcular utilizador");
        // Este atraso só existe para simular muito trabalho. Deve ser retirado antes de
        // publicar o código. Senão o programa fica muito lento
        long fim = System.nanoTime();
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        associarNotificacao();
    }

    public static void associarNotificacao() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A associar notificação");
        ControladorMorada.ordenarTabela();
    }
}
