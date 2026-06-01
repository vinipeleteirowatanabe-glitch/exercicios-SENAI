package Desafio04;

/**
 *
 * @author Aluno
 */
public class Estetica extends Servico {
  private String tipo;
  public Estetica(String placa, String modelo, String tipo) {
        super(placa, modelo, "Estacionamento");
        this.tipo = tipo;
    }

    @Override
    public String getTipoServico() {
        return tipo;
    }

    @Override
    public double calcularTotal() {

        if (tipo.equals("Lavagem Simples")) {
            return 30.0;
        }

        if (tipo.equals("Lavagem Completa")) {
            return 50.0;
        }

        return 0;
    }
}
