
package Ex48;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aluno
 */
public class Garagem {
     // AGREGAÇÃO: Uma lista de Veículos.
    // A Garagem "tem" veículos, mas os veículos existem mesmo se a garagem for demolida.
    private List<Veiculo> frota;

    public Garagem() {
        this.frota = new ArrayList<>();
    }

    public void estacionar(Veiculo v) {
        this.frota.add(v);
        System.out.println("Veículo " + v.getModelo() + " estacionado na garagem.");
    }
    
    public void listarFrota() {
        System.out.println("--- Relatório da Garagem ---");
        for (Veiculo v : frota) {
            System.out.println("- " + v.getModelo());
        }
    }
}
