import java.util.Scanner;

public class TesteCentralAtendimento {
  public static void main(String[] args) {

    
    CentralAtendimento central = new CentralAtendimento();

    Scanner sc = new Scanner(System.in);
    int opcao;

    do {
      System.out.println("Digite sua opção:\n");
      System.out.println("1 - Abrir Processo \n2 - Atender Próximo \n3 - Desfazer Último Atendimento \n4 - Listar Pendentes \n5 - Listar Histórico \n0 - Sair \nEscolha: ");
      
      opcao = sc.nextInt();
      sc.nextLine();

      
       switch (opcao) {

        case 1:
          System.out.print("Solicitante: ");
          String nome = sc.nextLine();

          System.out.print("Tipo de serviço: ");
          String tipo = sc.nextLine();

          System.out.print("Prioridade (1 = baixa, 2 = normal, 3 = urgente): ");
          int prioridade = sc.nextInt();

          Processo p = new Processo(nome, tipo, prioridade);
          central.abrirProcesso(p);

          System.out.println("Processo criado!");
          break;

        case 2:
          Processo atendido = central.atenderProximo();

          if (atendido != null) {
            System.out.println("Atendido: " + atendido);
          }
          break;

        case 3:
          central.desfazerUltimoAtendimento();
          System.out.println("Último atendimento desfeito!");
          break;

        case 4:
          System.out.println("\nPendentes:");
          central.listarPendentes();
          break;

        case 5:
          System.out.println("\nHistórico:");
          central.listarHistorico();
          break;

        case 0:
         System.out.println("Encerrando...");
          break;

       default:
         System.out.println("Opção inválida!");
      }
    } while (opcao != 0);

    sc.close();
  }
}
