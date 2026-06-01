
package Ex48;

/**
 *
 * @author Aluno
 */
public class sistemafrota {

    
    public static void main(String[] args) {
          System.out.println("=== SISTEMA DE GESTÃO DE FROTAS ===\n");

        // 1. HERANÇA e COMPOSIÇÃO
        // Ao criar o Caminhão, o Motor é criado automaticamente dentro dele (Composição).
        Caminhao scania = new Caminhao("Scania 113H", "360 cv", 16000);
        Caminhao ford = new Caminhao("Ford F-600", "161 cv", 6500);
        Carro civic = new Carro("Manual", "Civic", "200 cv");
        Carro ferrari = new Carro("Automatico", "Ferrari 458", "467 cv");
        Moto kawasaki = new Moto(998, "Kawasaki Ninja", "326 cv");
        Moto xj6 = new Moto(600, "XJ6", "77,5 cv");
        // 2. ASSOCIAÇÃO
        // Criamos o motorista separado (ele existe independente do caminhão).
        Motorista mot1 = new Motorista("Mônica");
        Motorista mot2 = new Motorista("Cebolinha");
        
        // Agora fazemos o vínculo. O Caminhão passa a "conhecer" o motorista.
        scania.setMotorista(mot1);
        
        scania.ligar();          // Usa o Motor (Composição)
        scania.exibirMotorista(); // Usa o Motorista (Associação)
        scania.enviarCoordenadasGPS(); // Usa a Interface

        System.out.println("\n--------------------------------");

        // 3. DEPENDÊNCIA
        // A bomba existe. O caminhão existe. Eles interagem apenas agora.
        BombaDeCombustivel bombaPosto = new BombaDeCombustivel();
        bombaPosto.abastecer(scania, 500); // Scania é passado temporariamente
        
        System.out.println("--------------------------------\n");

        // 4. AGREGAÇÃO
        // A Garagem agrupa os veículos.
        Garagem garagemCentral = new Garagem();
        
        System.out.println(">> Fim do expediente, guardando a frota...");
        garagemCentral.estacionar(scania);
        garagemCentral.estacionar(ford); // Ford sem motorista, sem problemas.
        
        System.out.println("");
        garagemCentral.listarFrota();
    }
  }
    


