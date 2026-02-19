package jokes;

import lombok.Data;

@Data
public abstract class Joke {
    String joke;

    public abstract void printJoke();
}
