package util;

import com.fasterxml.jackson.databind.JsonNode;
import entity.ThreadOperation;
import jokes.Joke;
import service.ApiService;
import service.JokeService;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;


public class JokeCallable {

    public JokeCallable() {
    }

    public Callable<ThreadOperation> getJokes() {
        return () -> {
            long startTime = System.nanoTime();

            ApiService apiService = new ApiService();
            JokeService jokeService = new JokeService();

            Set<Joke> jokes = new HashSet<>();

            JsonNode kanyeRestRequest = apiService.getApiData("https://api.kanye.rest");
            JsonNode chuckNorrisRequest = apiService.getApiData("https://api.chucknorris.io/jokes/random");
            JsonNode whatTrumpThinksRequest = apiService.getApiData("https://api.whatdoestrumpthink.com/api/v1/quotes/random");
            JsonNode programmingJokeRequest = apiService.getApiData("https://v2.jokeapi.dev/joke/Coding?type=single");
            JsonNode geekJokeRequest = apiService.getApiData("https://geek-jokes.sameerkumar.website/api?format=json");
            JsonNode randomJokeRequest = apiService.getApiData("https://official-joke-api.appspot.com/random_joke");

            jokes.add(jokeService.kayneRestConverter(kanyeRestRequest));
            jokes.add(jokeService.chuckNorrisConverter(chuckNorrisRequest));
            jokes.add(jokeService.whatTrumpThinksConverter(whatTrumpThinksRequest));
            jokes.add(jokeService.programingJokeConverter(programmingJokeRequest));
            jokes.add(jokeService.geekJokeConverter(geekJokeRequest));
            jokes.add(jokeService.randomJokeConverter(randomJokeRequest));

            long durationMillis = TimeUnit.NANOSECONDS
                    .toMillis(System.nanoTime() - startTime);

            return new ThreadOperation(jokes, durationMillis);
        };
    }
}
