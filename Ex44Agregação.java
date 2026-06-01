
package Ex44Agregação;

/**
 *
 * @author Vinicius
 */
public class Ex44Agregação {

    public class Main {
    public static void main(String[] args) {

        Motor m = new Motor(200); // criado fora

        Carro c = new Carro("Honda", "Civic", "Preto", m);

        c.exibirDados();
    }
  }
}