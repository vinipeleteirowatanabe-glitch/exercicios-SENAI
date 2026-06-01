
package Ex48;

/**
 *
 * @author Aluno
 */
public class Carro extends Veiculo {
    String cambio;

    public Carro(String cambio, String modelo, String potenciaMotor) {
        super(modelo, potenciaMotor);
        this.cambio = cambio;
    }
    
     @Override
    public void ligar() {
        // Acessando o objeto 'motor' que foi herdado
        System.out.println("Carro " + this.modelo + " ligado! Motor " 
                + this.motor.getPotencia() + " roncando.");
        System.out.println("O ar-condicionado esta ligado!");
    }
    
       @Override
    public void enviarCoordenadasGPS() {
        System.out.println("GPS: Carro localizado na Rodovia BR-101. \n 4G ATIVO!");
    }
}
