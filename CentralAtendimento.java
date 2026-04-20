public class CentralAtendimento {

  private PilhaProcesso pilhaPrincipal;
  private PilhaProcesso pilhaAuxiliar;

  public CentralAtendimento(){
    this.pilhaPrincipal = new PilhaProcesso();
    this.pilhaAuxiliar = new PilhaProcesso();
  }

  public void abrirProcesso(Processo p){
    pilhaPrincipal.push(p);
    
    while (!pilhaAuxiliar.pilhaVazia()) {
      pilhaAuxiliar.pop();
    }
  }

  public Processo atenderProximo(){
    Processo atendido = pilhaPrincipal.pop();
    pilhaAuxiliar.push(atendido);

    return atendido;
  }

  public void desfazerUltimoAtendimento(){
    Processo atendido = pilhaAuxiliar.pop();
    pilhaPrincipal.push(atendido);
  }

  public String listarPendentes() {
    return pilhaPrincipal.imprimir();
  }

  public String listarHistorico() {
    return pilhaAuxiliar.imprimir();
  }
}
