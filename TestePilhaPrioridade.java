public class TestePilhaPrioridade {
  public static void main(String[] args) {

    PilhaPrioridade pp = new PilhaPrioridade();

    Processo p1 = new Processo("João", "Suporte Técnico", 2);

    Processo p2 = new Processo("Maria", "Financeiro", 1);
    

    Processo p3 = new Processo("Carlos", "TI", 3);

    pp.push(p1);
    pp.push(p2);
    pp.push(p3);

    System.out.println("Primeiro Atendimento:\n" + pp.pop());
    pp.listar();       
  }
}
