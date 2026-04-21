public class TesteVetorDinamico {
  public static void main(String[] args) {
    VetorDinamico vd = new VetorDinamico(4);
    for(int i = 1; i <=10; i++){
      vd.adiciona(new Processo("Pessoa "+ i, "Servico", (i % 3)+1));
      System.out.println(vd.listar());
    }
    while(!vd.vetorVazio()){
      System.out.println(vd.reduz());
      System.out.println(vd.listar());
    }
  }
}
