package jokes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProgramingJoke extends Joke{
    @JsonProperty("joke")
    String joke;

    @Override
    public String toString(){
        return "Programing joke: " + joke;
    }
    public void printJoke(){
        System.out.println(this.toString());
    }
}
