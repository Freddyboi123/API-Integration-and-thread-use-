package app;

import com.fasterxml.jackson.databind.JsonNode;
import entity.ThreadOperation;
import jokes.Joke;
import service.ApiService;
import service.JokeService;
import util.SingleThreadExecutor;

import java.net.http.HttpHeaders;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        String[] urls = new String[]{
                "https://api.chucknorris.io/jokes/random",
                "https://api.kanye.rest",
                "https://api.whatdoestrumpthink.com/api/v1/quotes/random",
                "https://v2.jokeapi.dev/joke/Coding?type=single",
                "https://geek-jokes.sameerkumar.website/api?format=json",
                "https://official-joke-api.appspot.com/random_joke"
        };
        ExecutorService executor = Executors.newSingleThreadExecutor();
        SingleThreadExecutor singleThreadExecutor = new SingleThreadExecutor();
        Set<Joke> jokes = (Set<Joke>) singleThreadExecutor.newCallable().call();
        Future<ThreadOperation> =  executor.submit(singleThreadExecutor.newCallable());
        jokes.forEach(Joke::printJoke);
    }
}