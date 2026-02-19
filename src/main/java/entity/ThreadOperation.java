package entity;

import jokes.Joke;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.security.PrivateKey;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Data

public class ThreadOperation {
    private Set<Joke> setOfJokes;
    private long durationOfTask;

    public ThreadOperation(Set<Joke> setOfJokes, long startTime){
        this.setOfJokes = setOfJokes;
        this.durationOfTask = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);
    }
}
