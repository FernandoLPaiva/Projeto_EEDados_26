public class TestePilhaProcesso {
  public static void main(String[] args) {

    PilhaProcesso pilha = new PilhaProcesso();

    Processo p1 = new Processo("João", "Suporte Técnico", 2);

    Processo p2 = new Processo("Maria", "Financeiro", 1);
    p2.setDataHora("09/03/2026 10:05");

    Processo p3 = new Processo("Carlos", "TI", 3);
  
    pilha.push(p1);
    pilha.push(p2);
    pilha.push(p3);

    System.out.println(pilha.imprimir());

    System.out.println("Ultimo processo:" + pilha.peek());

    System.out.println("Removido: " + pilha.pop());

    System.out.println(pilha.imprimir());
  }
}
