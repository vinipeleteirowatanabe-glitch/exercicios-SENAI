package Ex47;

/**
 *
 * @author Aluno
 */
public class jogoRPG {

    public static void main(String[] args) {
        System.out.println("Esses são os heróis escolhidos para salvar os programadores da inteligencia artificial");

        Guerreiro guilherme = new Guerreiro("Guilherme", 100);
        Mago erick = new Mago("Erick", 100);
        ProgramadorJava vinicius = new ProgramadorJava("Vinicius", 6767);

        System.out.println("O lendario guerreiro destemido Guilherme!");
        System.out.println("O grande mago negro Erick!");
        System.out.println("E O TÃO TEMIDO... \n"
                + " O GUERREIRO DA PROFECIA \n O MAIOR HERÓI QUE JA PISOU NA TERRA "
                + "\n VINICIUS! O PROGRAMADOR JAVA");

        System.out.println("============");
        System.out.println("Dados dos Heróis:");
        System.out.println("");
        guilherme.exibirDados();
        erick.exibirDados();
        vinicius.exibirDados();

        System.out.println("============");

        System.out.println("COMBATE!!!");
        guilherme.atacar();
        erick.atacar();
        vinicius.atacar();

        System.out.println("FIM DO COMBATE!" + "\n Os Heróis derrotaram o inimigo!");
    }

}
