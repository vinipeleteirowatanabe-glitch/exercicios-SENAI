
package Ex45Smartphone;

/**
 *
 * @author Vinicius
 */
public class ControleRemoto {

  
   
    public static void main(String[] args) {

        LampadaInteligente lampada = new LampadaInteligente();
        SmartTV tv = new SmartTV();
        CaixaDeSom som = new CaixaDeSom();

        lampada.ligar();
        tv.ligar();
        som.ligar();
    }
    
}
