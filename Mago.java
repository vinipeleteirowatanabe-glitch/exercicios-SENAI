
package Ex47;

/**
 *
 * @author Aluno
 */
public class Mago extends Personagem {
    
    public Mago(String Nome, int Nivel) {
        super(Nome, Nivel);
    }
    
    @Override 
    public void atacar() {
        System.out.println("O Mago" + "" + getNome() + "" + "lançou uma Bola de Fogo suprema coberta com granulado de chocolate!");
    }
}
