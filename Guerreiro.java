
package Ex47;

/**
 *
 * @author Aluno
 */
public class Guerreiro extends Personagem {

    public Guerreiro(String Nome, int Nivel) {
        super(Nome, Nivel);
    }

   @Override 
   public void atacar(){
       System.out.println("O Guerreiro" + "" + getNome() + "" + "desferiu um golpe poderoso com sua Espada de plástico reciclável!");
   }
}
