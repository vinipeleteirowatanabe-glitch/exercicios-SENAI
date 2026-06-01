
package pokeapi;


/**
 *
 * @author Aluno
 */
public class Pokemon {
    private String name;
    private String url; // A PokéAPI retorna a URL de detalhes na lista principal

    // Getters e Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }
}

// Classe auxiliar para a lista (Wrapper)
class PokemonResponse {

    java.util.List<Pokemon> results;
}
