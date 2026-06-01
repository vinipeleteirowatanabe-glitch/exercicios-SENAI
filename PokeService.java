
package pokeapi;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
/**
 *
 * @author Aluno
 */
public class PokeService {
    private static final String API_URL = "https://pokeapi.co/api/v2/pokemon?limit=151";
    
    public static PokemonResponse fetchPokemons() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return new Gson().fromJson(response.body(), PokemonResponse.class);
    }
}

