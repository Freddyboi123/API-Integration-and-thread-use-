package util;

import com.fasterxml.jackson.databind.JsonNode;
import jokes.Joke;
import service.ApiService;

import java.util.concurrent.Callable;
import java.util.function.Function;

public class JokeFetchTask implements Callable<Joke> {

    private final String url;
    private final Function<JsonNode, Joke> converter;
    private final ApiService apiService = new ApiService();

    public JokeFetchTask(String url, Function<JsonNode, Joke> converter) {
        this.url = url;
        this.converter = converter;
    }

    @Override
    public Joke call() {
        JsonNode jsonNode = apiService.getApiData(url);
        return converter.apply(jsonNode);
    }
}