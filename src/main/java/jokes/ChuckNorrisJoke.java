package jokes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties (ignoreUnknown = true)
public class ChuckNorrisJoke extends Joke {
    @JsonProperty("value")
    private String joke;

    @Override
    public String toString() {
        return "ChuckNorris joke: " + joke;
    }

    public void printJoke(){
        System.out.println(this.toString());
    }

}
