public class PilhaProcesso {
  
  private VetorDinamico dados;

  public PilhaProcesso() {
    this.dados = new VetorDinamico();
  }

  public boolean pilhaCheia(){
    return dados.vetorCheio();
  }

   public boolean pilhaVazia(){
    return dados.vetorVazio();
  }

  public int tamanho(){
    return dados.tamanho();
  }

  public void push(Processo p){
    dados.adiciona(p);
    
  }

  public Processo pop(){
    if (pilhaVazia()) {
    throw new PilhaVaziaException("Pilha vazia!");
    }
    return dados.reduz();
  }

  public Processo peek(){
    if (pilhaVazia()) {
    throw new PilhaVaziaException("Pilha vazia!");
    }
    return dados.ultimoProcesso();
  }

  public String imprimir(){
    if(pilhaVazia()) {
      return "pilha Vazia";
    }
    String s = "";
    for(int i = dados.tamanho() - 1; i >= 0; i--){
      s += dados.obter(i) + "\n";
    }
    return s;
  }
}
