package jokes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)

public class KanyeRest extends Joke{
    @JsonProperty("quote")
    private String joke;

    @Override
    public String toString() {
        return "KayneRest joke: " + joke;
    }

    public void printJoke(){
        System.out.println(this.toString());
    }
    }
