package util;

import com.fasterxml.jackson.databind.JsonNode;
import entity.ThreadOperation;
import jokes.Joke;
import service.ApiService;
import service.JokeService;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class SingleThreadExecutor {
    ExecutorService executorService = Executors.newSingleThreadExecutor();

    public SingleThreadExecutor() {
    }

    Callable<ThreadOperation> getJokes() -> {
                long startTime = System.nanoTime();

                //Initialize services
                ApiService apiService = new ApiService();
                JokeService jokeService = new JokeService();

                //create the set we are gonna store information in
                Set<Joke> jokes = new HashSet<>();

                //Sends HTTP requests
                JsonNode KanyeRestRequest = apiService.getApiData("https://api.kanye.rest");
                JsonNode ChuckNorrisRequest = apiService.getApiData("https://api.chucknorris.io/jokes/random");
                JsonNode WhatTrumpThinksRequest = apiService.getApiData("https://api.whatdoestrumpthink.com/api/v1/quotes/random");
                JsonNode ProgramingJokeRequest = apiService.getApiData("https://v2.jokeapi.dev/joke/Coding?type=single");
                JsonNode GeekJokeRequest = apiService.getApiData("https://geek-jokes.sameerkumar.website/api?format=json");
                JsonNode RandomJokeRequest = apiService.getApiData("https://official-joke-api.appspot.com/random_joke");

                //Converts JSON to jokes
                Joke kanyeRestJoke = jokeService.kayneRestConverter(KanyeRestRequest);
                Joke chuckNorrisJoke = jokeService.chuckNorrisConverter(ChuckNorrisRequest);
                Joke whatTrumpThinksJoke = jokeService.whatTrumpThinksConverter(WhatTrumpThinksRequest);
                Joke programingJoke = jokeService.programingJokeConverter(ProgramingJokeRequest);
                Joke geekJoke = jokeService.geekJokeConverter(GeekJokeRequest);
                Joke randomJoke = jokeService.randomJokeConverter(RandomJokeRequest);

                //Add jokes to the set
                jokes.add(kanyeRestJoke);
                jokes.add(chuckNorrisJoke);
                jokes.add(whatTrumpThinksJoke);
                jokes.add(programingJoke);
                jokes.add(geekJoke);
                jokes.add(randomJoke);


                //return the set and the duration of the task in one entity
                return new ThreadOperation(jokes,startTime);
            }
        };

