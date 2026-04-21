import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Processo {

  private int protocolo;
  private String solicitante;
  private String tipoServico;
  private int prioridade;
  private String dataHora;
  private static int contador = 0;

  public Processo(String solicitante, String tipoServico,int prioridade){
    contador ++;
    this.protocolo = contador;
    this.solicitante = solicitante;
    this.tipoServico = tipoServico;
    this.prioridade = prioridade;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    this.dataHora = LocalDateTime.now().format(formatter);
  }

  public int getProtocolo(){
    return protocolo;
  }
  
  public String getSolicitante(){
    return solicitante;
  }

  public String getTipoServico(){
    return tipoServico;
  }

  public int getPrioridade() {
    return prioridade;
  }

  public String getDataHora(){
    return dataHora;
  }

  public void setSolicitante(String solicitante){
    this.solicitante = solicitante;
  }

  public void setTipoServico(String tipoServico){
    this.tipoServico = tipoServico;
  }

  public void setPrioridade(int prioridade) {
    this.prioridade = prioridade;
  }

  public void setDataHora(String dataHora){
    this.dataHora = dataHora;
  }

  @Override
  public String toString(){
    String nivel = "";

    if (prioridade == 1) {
      nivel = "Baixa";
    }
    else if (prioridade == 2) {
      nivel = "Normal";
    }
    else if (prioridade == 3) {
      nivel = "Urgente";
    }
    return String.format("[#%03d] %s | %s | %s | %s", protocolo, solicitante, tipoServico, nivel, dataHora + "\n");
  }

  @Override
  public boolean equals(Object obj) {
    // Verifica se é o mesmo objeto
    if (this == obj) {
        return true;
    }

    // Verifica se é nulo ou de outra classe
    if (obj == null || getClass() != obj.getClass()) {
        return false;
    }

    // Passar  para Processo
    Processo outro = (Processo) obj;

    // Compara Protocolo
    return this.protocolo == outro.protocolo;
  }
}
