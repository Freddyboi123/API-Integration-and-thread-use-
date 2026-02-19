package app;

import com.fasterxml.jackson.databind.JsonNode;
import entity.ThreadOperation;
import jokes.Joke;
import service.ApiService;
import service.JokeService;
import util.JokeCallable;
import util.JokeFetchTask;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        //Executor 1 is created
        ExecutorService executor = Executors.newSingleThreadExecutor();

        //jokeService created
        JokeService jokeService = new JokeService();

        //Work load for executor 1 is made
        JokeCallable JokeCallable = new JokeCallable();

        //here we get a future for the workload done
        Future<ThreadOperation> future = executor.submit(JokeCallable.getJokes());
        ThreadOperation threadOperation = future.get();

//        for (Joke joke : threadOperation.getSetOfJokes()){
//            joke.printJoke();
//        }
//
//        System.out.println(threadOperation.getDurationOfTask());
        executor.shutdown();



        ExecutorService executor2 = Executors.newFixedThreadPool(3);


        //we create a List of all our URL and there appropriate converter.
        List<JokeFetchTask> allJokeRequest = new ArrayList<>(); {
            allJokeRequest.add(new JokeFetchTask("https://api.chucknorris.io/jokes/random",jokeService::chuckNorrisConverter));
            allJokeRequest.add(new JokeFetchTask("https://api.kanye.rest",jokeService::kayneRestConverter));
            allJokeRequest.add(new JokeFetchTask("https://api.whatdoestrumpthink.com/api/v1/quotes/random",jokeService::whatTrumpThinksConverter));
            allJokeRequest.add(new JokeFetchTask("https://v2.jokeapi.dev/joke/Coding?type=single",jokeService::programingJokeConverter));
            allJokeRequest.add(new JokeFetchTask("https://geek-jokes.sameerkumar.website/api?format=json",jokeService::geekJokeConverter));
            allJokeRequest.add(new JokeFetchTask("https://official-joke-api.appspot.com/random_joke",jokeService::randomJokeConverter));
        }

        //We tell the executor to execute the call function of all objects in the list
        List<Future<Joke>> futureList = executor2.invokeAll(allJokeRequest);


        Set<Joke> allJokes = new HashSet<>();
        //We make every future into a joke in the joke set.
        for (Future<Joke> futureJoke : futureList){
            allJokes.add(futureJoke.get());
        }
        allJokes.forEach(Joke::printJoke);
        executor2.shutdown();
    }
}