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
    Processo atendido = pilhaPrincipal.pop();

    if (atendido != null) {
      pilhaAuxiliar.push(atendido);
    }
    return atendido;
  }

  public void desfazerUltimoAtendimento(){
    Processo atendido = pilhaAuxiliar.pop();
    
    if (atendido != null) {
      pilhaPrincipal.push(atendido);
    }
  }

  public void listarPendentes() {
    pilhaPrincipal.listar();
  }

  public void listarHistorico() {
    pilhaAuxiliar.listar();
  }
}
