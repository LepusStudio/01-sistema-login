package br.edu.ifce.infinitesprint;

/**
 * Ponto de integracao com o modulo Agenda de Contatos (feito por outra pessoa da equipe).
 *
 * Quando a Agenda estiver pronta:
 *  1. troque disponivel() para devolver true;
 *  2. em abrir(), chame a janela da Agenda, por exemplo:
 *       javax.swing.SwingUtilities.invokeLater(() -> new br.edu.ifce.agenda.JanelaAgenda().setVisible(true));
 */
final class ModuloAgenda {

    private ModuloAgenda() { }

    static boolean disponivel() {
        return false;
    }

    static void abrir() {
        // sera preenchido na integracao
    }
}