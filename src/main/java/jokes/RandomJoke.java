package jokes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RandomJoke extends Joke{
    @JsonProperty("setup")
    String setUp;
    @JsonProperty("punchline")
    String punchLine;

    @Override
    public String toString(){
        return "Random Joke: " + "\n" + "Setup: "+  setUp + "\n" + "PunchLine: " + punchLine;
    }
    public void printJoke(){
        System.out.println(this.toString());
    }

}
