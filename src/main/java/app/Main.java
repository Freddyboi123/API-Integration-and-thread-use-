package app;

import entity.ThreadOperation;
import jokes.Joke;
import util.JokeCallable;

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
        JokeCallable JokeCallable = new JokeCallable();


        Future<ThreadOperation> future =
                executor.submit(JokeCallable.getJokes());
        ThreadOperation threadOperation = future.get();

        for (Joke joke : threadOperation.getSetOfJokes()){
            joke.printJoke();
        }
        System.out.println(threadOperation.getDurationOfTask());
        executor.shutdown();
    }
}