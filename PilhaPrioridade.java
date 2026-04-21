public class PilhaPrioridade {
  private PilhaProcesso baixa;
  private PilhaProcesso normal;  
  private PilhaProcesso urgente;

  public PilhaPrioridade() {
    baixa = new PilhaProcesso();
    normal = new PilhaProcesso();
    urgente = new PilhaProcesso();
  }

  public void push(Processo p) {
    switch (p.getPrioridade()) {
      case 1:
        baixa.push(p);
        break;
      case 2:
        normal.push(p);
        break;
      case 3:
        urgente.push(p);
        break;
      default:
        System.out.println("Prioridade inválida");
    }
  }

  public Processo pop() {
    if (!urgente.pilhaVazia()) {
      return urgente.pop();
    } 
    else if (!normal.pilhaVazia()) {
      return normal.pop();
    } 
    else if (!baixa.pilhaVazia()) {
      return baixa.pop();
    } 
    else {
      throw new PilhaVaziaException("Pilha vazia!");
    }
  }
    
  public Processo peek() {
    if (!urgente.pilhaVazia()) {
      return urgente.peek();
    } 
    else if (!normal.pilhaVazia()) {
      return normal.peek();
    } 
    else if (!baixa.pilhaVazia()) {
      return baixa.peek();
    } 
    else {
      throw new PilhaVaziaException("Pilha vazia!");
    }
  }

  public int tamanho() {
    return urgente.tamanho() + normal.tamanho() + baixa.tamanho();
  }

  public void listar() {
    System.out.print("Atendimentos Urgentes\n" + urgente.imprimir() + "\n");
        
    System.out.print("Atendimentos Normais\n" +normal.imprimir()+ "\n");

    System.out.print("Atendimentos Baixa\n" +baixa.imprimir()+ "\n");
  }
}



