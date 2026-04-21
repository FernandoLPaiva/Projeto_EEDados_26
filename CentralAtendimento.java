public class CentralAtendimento {

  private PilhaPrioridade pilhaPrincipal;
  private PilhaPrioridade pilhaAuxiliar;

  public CentralAtendimento(){
    this.pilhaPrincipal = new PilhaPrioridade();
    this.pilhaAuxiliar = new PilhaPrioridade();
  }

  public void abrirProcesso(Processo p){
    pilhaPrincipal.push(p);
    
    while (pilhaAuxiliar.tamanho() > 0) {
      pilhaAuxiliar.pop();
    }
  }

  public Processo atenderProximo(){
    try {
    Processo atendido = pilhaPrincipal.pop();

    if (atendido != null) {
      pilhaAuxiliar.push(atendido);
    }

    return atendido;

  } catch (PilhaVaziaException e) {
    System.out.println("Nenhum processo");
    return null;
  }
  }

  public void desfazerUltimoAtendimento(){
    if (pilhaAuxiliar.tamanho() ==0) {
      System.out.println("Nada para desfazer!");
      return;
    }

    Processo atendido = pilhaAuxiliar.pop();
    pilhaPrincipal.push(atendido);
  }

  public void listarPendentes() {
    pilhaPrincipal.listar();
  }

  public void listarHistorico() {
    pilhaAuxiliar.listar();
  }
}
