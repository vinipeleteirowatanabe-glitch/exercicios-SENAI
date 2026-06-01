
package Ex47;

/**
 *
 * @author Aluno
 */
public abstract class Personagem {
    private String Nome;
    private int Nivel;

    public Personagem(String Nome, int Nivel) {
        this.Nome = Nome;
        this.Nivel = Nivel;
    }
     public void exibirDados() {
        System.out.println("Herói: " + Nome + " (Nível " + Nivel + ")");
     }
      
     
      
    public abstract void atacar();

    public String getNome() {
        return Nome;
    }

    public int getNivel() {
        return Nivel;
    }
}
