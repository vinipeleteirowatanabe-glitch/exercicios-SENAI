
package Ex47;

/**
 *
 * @author Aluno
 */
public class ProgramadorJava extends Personagem{

    public ProgramadorJava(String Nome, int Nivel) {
        super(Nome, Nivel);
    }

    @Override
    public void atacar() {
       System.out.println("O ProgramadorJava" + "" + getNome() + "" + "desabilitou o sistema de defesa inimigo!");
    }
    
}
