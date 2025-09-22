package desafio;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class des1g {
    public static void main(String[] args) {
        ArrayList<String> tarefas = new ArrayList<String>();
        ArrayList<String> concluidas = new ArrayList<String>();

        while (true) {

            String n = JOptionPane.showInputDialog("1- ADICIONAR TAREFA\n2- CONCLUIR TAREFA\n3- LISTAR TAREFAS\n4- SAIR");

            // Se o usuário fechar a janela ou clicar em "cancelar"
            if (n == null) {
                break; // Encerra o loop e o programa
            }
            
            switch (n) {
                case "1":
                    String novaTarefa = JOptionPane.showInputDialog("Adicione a tarefa:");
                    if (novaTarefa != null && !novaTarefa.isEmpty()) {
                        tarefas.add(novaTarefa);
                    }
                    break;

                case "2":
                    String tarefaParaConcluir = JOptionPane.showInputDialog("Qual tarefa você concluiu?\n" + tarefas);
                    
                    // O método .remove() retorna true se encontrou e removeu o item
                    boolean conseguiuRemover = tarefas.remove(tarefaParaConcluir);

                    if (conseguiuRemover) {
                        concluidas.add(tarefaParaConcluir); // Adiciona na lista de concluídas
                        JOptionPane.showMessageDialog(null, "Tarefa marcada como concluída!");
                    } else {
                        // Avisa o usuário se ele digitou algo errado e a tarefa não foi encontrada
                        if (tarefaParaConcluir != null) {
                           JOptionPane.showMessageDialog(null, "Tarefa não encontrada. Verifique se digitou corretamente.");
                        }
                    }
                    break;
                    
                case "3":
                    // Forma bem simples de mostrar as listas
                    String listaDeTarefas = "TAREFAS A FAZER:\n" + tarefas + "\n\nTAREFAS CONCLUÍDAS:\n" + concluidas;
                    JOptionPane.showMessageDialog(null, listaDeTarefas);
                    break;

                case "4":
                    JOptionPane.showMessageDialog(null, "Saindo...");
                    return; // Encerra o programa

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!", "ERRO", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}