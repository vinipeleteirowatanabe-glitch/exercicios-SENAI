
package Ex46GPS;

/**
 *
 * @author Vinicius
 */
public abstract class Barco extends Veiculo implements conectar{
    
    public Barco(String modelo) {
        super(modelo);
    }
    @Override
    public String mover() {
        return "O barco esta navegando em alto mar";
    }
    
}
