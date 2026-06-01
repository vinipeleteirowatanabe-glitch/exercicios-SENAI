package Desafio04;

import java.time.Duration;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Aluno
 */
public class Estacionamento extends Servico {

       private String entrada;
    private String saida;

    public Estacionamento(String placa, String modelo, String entrada, String saida) {
        super(placa, modelo, "Estacionamento");
        this.entrada = entrada;
        this.saida = saida;
    }

    @Override
    public String getTipoServico() {
        return "Estacionamento";
    }

    @Override
    public double calcularTotal() {

        if (entrada.isEmpty() || saida.isEmpty()) {
            return 0;
        }

        LocalTime horaEntrada = LocalTime.parse(entrada);
        LocalTime horaSaida = LocalTime.parse(saida);

        long horas = Duration.between(horaEntrada, horaSaida).toHours();

        if (horas == 0) {
            horas = 1;
        }

        return horas * 10.0; // R$10 por hora
    }
}
