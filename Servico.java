package Desafio04;

/**
 *
 * @author Aluno
 */
public abstract class Servico {

    protected String placa;
    protected String modelo;
    protected String tipoServico;

    public Servico(String placa, String modelo, String tipoServico) {
        this.placa = placa;
        this.modelo = modelo;
        this.tipoServico = tipoServico;
    }

    public String getTipoServico() {
        return tipoServico;
    }

    public abstract double calcularTotal();
}
