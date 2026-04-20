public class VetorDinamico {
  private Processo[] dados;
  private int capacidade;
  private int ocupacao;

  public VetorDinamico(int capacidade){
    this.dados = new Processo[capacidade];
    this.capacidade = capacidade;
    this.ocupacao = 0;
  }

  public VetorDinamico(){
    this(4);
  }

  public boolean vetorCheio(){
    return ocupacao == capacidade;
  }

  public boolean vetorVazio(){
    return ocupacao == 0;
  }

   public int tamanho(){
    return ocupacao;
  }

  public void redimensionar(int novacapacidade){
    Processo[] temp = new Processo[novacapacidade];  
    for(int i = 0; i < ocupacao; i++){
      temp[i] = dados[i];
    }
    dados = temp;
    capacidade = novacapacidade;
  }

  public void adiciona(Processo processo){
    if(vetorCheio()){
      redimensionar(capacidade*2);
    }
    dados[ocupacao++] = processo;
  }

  public Processo reduz(){
    if(vetorVazio()){
      return null;
    }
    Processo aux = dados[--ocupacao];
    if(capacidade >=4 && ocupacao < capacidade/4){
      redimensionar(capacidade/2);
    }
    return aux;
  }

  public int buscarPorProtocolo(int protocolo){
    for(int i = 0; i < ocupacao; i++){
      if(dados[i].getProtocolo() == protocolo){
        return i;
      }
    }
    return -1;
  }

  public Processo ultimoProcesso() {
    if (vetorVazio()) {
        return null;
    }
    return dados[ocupacao - 1];
  }

  public Processo obter(int o){
  if(o < 0 || o >= ocupacao){
    return null;
  }
  return dados[o];
}

  public String listar(){
    if(vetorVazio()) {
      return "Vetor Vazio";
    }
    String s = "";
    for(int i = 0; i < ocupacao; i++){
      s += dados[i] + "\n";
    }
    return "Capacidade = " + capacidade + ", Ocupacao = " + ocupacao +"\n" + s;
  }  
}
