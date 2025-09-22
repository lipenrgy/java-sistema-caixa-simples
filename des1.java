package desafio;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JOptionPane;

public class des1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<String> tarefa = new ArrayList<String>();
		ArrayList<String> concluido = new ArrayList<String>();
		
		String n;
		
		while (true) {

			n= JOptionPane.showInputDialog(" 1-ADICIONAR TAREFAS\n 2-TAREFAS CONCLUIDAS\n 3-LISTA TAREFAS\n 4-SAIR");
			switch(n) {
			case "1":
				//para adicionar
				tarefa.add(JOptionPane.showInputDialog("Adicione a tarefa: "));
				break;
				
			case "2":
				concluido.add(JOptionPane.showInputDialog("Selecione as tarefas que voce marcar como concluido\n" + tarefa));
				
				break;
			case "3":
					JOptionPane.showMessageDialog(null, "As tuas tarefas: \n"+ tarefa);
					JOptionPane.showMessageDialog(null, "As concluidas: \n" + concluido);
				break;
				
			case "4":
				JOptionPane.showInternalMessageDialog(null, "Saindo...");
				return;
			default:
				JOptionPane.showInternalMessageDialog(null, "ERROR ", "VIADO", JOptionPane.ERROR_MESSAGE);			
			
					
				}
			sc.close();
		}
		

		
	}
}
