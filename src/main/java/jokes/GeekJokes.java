package jokes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeekJokes extends Joke{
    @JsonProperty("joke")
    String joke;

    @Override
    public String toString(){
        return "Geek joke: " + joke;
    }

    public void printJoke(){
        System.out.println(this.toString());
    }
}
