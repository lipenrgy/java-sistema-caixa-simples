package desafio;

import javax.swing.JOptionPane;
import java.text.NumberFormat; 
import java.util.Locale;       

public class des2 {

	public static void main(String[] args) {
		double acumuladora = 0;
		NumberFormat formatadorMoeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

		while (true) {
			String menu = JOptionPane.showInputDialog(
					"Total Parcial: " + formatadorMoeda.format(acumuladora) + "\n\n"
					+ "Escolha uma opção:\n"
					+ "1 - Registrar produto\n"
					+ "2 - Finalizar compra\n"
					+ "3 - Sair");
			
			if (menu == null) {
				break; 
			}

			switch (menu) {
				case "1":
					
					boolean entradaValida = false;
					while (!entradaValida) {
						String valorInput = JOptionPane.showInputDialog("Digite o preço do produto:");

						if (valorInput == null) {
							break;
						}

						try {
							double preco = Double.parseDouble(valorInput);
							if (preco >= 0) {
								acumuladora += preco;
								JOptionPane.showMessageDialog(null, "Produto registrado!");
								entradaValida = true; 
							} else {
								JOptionPane.showMessageDialog(null, "Valor inválido. Digite um número positivo.", "ERRO", JOptionPane.WARNING_MESSAGE);
							}
						} catch (NumberFormatException e) {
							JOptionPane.showMessageDialog(null, "Entrada inválida. Digite apenas números.", "ERRO", JOptionPane.ERROR_MESSAGE);
						}
					}
					break;

				case "2":
					if (acumuladora == 0) {
						JOptionPane.showMessageDialog(null, "Nenhum produto foi registrado ainda.");
						break;
					}

					double total = acumuladora;
					String mensagemFinal = "Total da compra: " + formatadorMoeda.format(total) + "\n";

					if (total > 100) {
						double valorDesconto = total * 0.10;
						total -= valorDesconto;
						mensagemFinal += "Desconto de 10%: -" + formatadorMoeda.format(valorDesconto) + "\n";
					}

					Object[] opcoesPagamento = {"Dinheiro", "Cartão", "PIX"};
					int escolhaPagamento = JOptionPane.showOptionDialog(null,
							"Valor a pagar: " + formatadorMoeda.format(total) + "\nEscolha a forma de pagamento:",
							"Pagamento",
							JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoesPagamento, opcoesPagamento[0]);

					switch (escolhaPagamento) {
						case 0: 
							boolean valorPagoValido = false;
							while (!valorPagoValido) {
								String valorPagoInput = JOptionPane.showInputDialog("Valor pago em dinheiro:");
								if (valorPagoInput == null) break; // Cancelou

								try {
									double valorPago = Double.parseDouble(valorPagoInput);
									if (valorPago >= total) {
										double troco = valorPago - total;
										mensagemFinal += "Valor pago: " + formatadorMoeda.format(valorPago) + "\n";
										mensagemFinal += "Troco: " + formatadorMoeda.format(troco);
										JOptionPane.showMessageDialog(null, mensagemFinal);
										valorPagoValido = true;
									} else {
										JOptionPane.showMessageDialog(null, "O valor pago é insuficiente.", "ERRO", JOptionPane.ERROR_MESSAGE);
									}
								} catch (NumberFormatException e) {
									JOptionPane.showMessageDialog(null, "Entrada inválida.", "ERRO", JOptionPane.ERROR_MESSAGE);
								}
							}
							break;
						
						case 1: 
							mensagemFinal += "Pagamento com Cartão efetuado!";
							JOptionPane.showMessageDialog(null, mensagemFinal);
							break;

						case 2: 
							double descontoPix = total * 0.02;
							total -= descontoPix;
							mensagemFinal += "Desconto PIX (2%): -" + formatadorMoeda.format(descontoPix) + "\n";
							mensagemFinal += "Valor final a pagar: " + formatadorMoeda.format(total);
							JOptionPane.showMessageDialog(null, mensagemFinal);
							break;
						
						default: 
							JOptionPane.showMessageDialog(null, "Pagamento cancelado. A compra continua aberta.");
							continue; 
					}

					
					int novaCompra = JOptionPane.showConfirmDialog(null, "Deseja iniciar uma nova compra?", "Nova Compra", JOptionPane.YES_NO_OPTION);
					if (novaCompra == JOptionPane.YES_OPTION) {
						acumuladora = 0; 
					} else {
						JOptionPane.showMessageDialog(null, "Obrigado por comprar conosco!");
						return;
					}
					break;

				case "3":
					int confirmarSaida = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
					if (confirmarSaida == JOptionPane.YES_OPTION) {
						JOptionPane.showMessageDialog(null, "Saindo...");
						return; 
					}
					break;

				default:
					JOptionPane.showMessageDialog(null, "Opção inválida!", "ERRO", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}