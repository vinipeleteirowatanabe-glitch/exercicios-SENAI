package Ex46GPS;

import javax.swing.JOptionPane;

/**
 *
 * @author Vinicius
 */
public class Gps {

    public static void main(String[] args) {
        // Veiculo v = new Veiculo("Modelo X"); 
         conectar c = null;
        String[] veiculos = {"carro", "moto", "barco"};

        JOptionPane.showOptionDialog(null, "Selecione o veiculo", "GPS",
                JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
                null, veiculos, veiculos[0]);

        String escolha = JOptionPane.showInputDialog("Informe o modelo do veículo:");
        int modelo = Integer.parseInt(escolha);

        if (escolha == null || escolha.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Operação cancelada ou modelo inválido.");
        }
   
       // if ( escolha == 0 ){
        //   Veiculo v = new Carro(modelo);
        }

      //  if (v != null) {


            String relatorio = "<html>"
                    + "<h2 style='color: blue;'>Relatório do Veículo</h2>"
                    + "<hr>"
                 //   + "<b>Tipo:</b> " + v.getClass().getSimpleName() + "<br>"
                //    + "<b>Modelo:</b> " + v.exibirDados() + "<br>"
                    + "<hr>"
                //    + "<b>Status:</b> " + c.ligar() + "<br>"
                //    + "<b>GPS:</b> " + c.conectarGPS() + "<br>"
                //    + "<b>Wi-Fi:</b> " + c.conectarWIFI() + "<br>"
                //    + "<b>Movimento:</b> <i>" + v.mover() + "</i>"
                    + "</html>";

          //  JOptionPane.showMessageDialog(null, relatorio);
        }
   // }
//}
