
package Ex48;

/**
 *
 * @author Aluno
 */
public class Moto extends Veiculo{
    int Cilindrada;

    public Moto(int Cilindrada, String modelo, String potenciaMotor) {
        super(modelo, potenciaMotor);
        this.Cilindrada = Cilindrada;
    }
    
    @Override
    public void ligar() {
        // Acessando o objeto 'motor' que foi herdado
        System.out.println("A Moto " + this.modelo + " esta ligada! Motor " 
                + this.motor.getPotencia() + "esta roncando... \n"
                        + "HAANDANDANDANDANDANDAN");
    }
    
     @Override
    public void enviarCoordenadasGPS() {
        System.out.println("GPS: Localização imprevisivel devido à velocidade");
    }
}
