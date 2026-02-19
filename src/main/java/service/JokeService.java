package service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jokes.*;

public class JokeService {
ObjectMapper objectMapper = new ObjectMapper();
    public KanyeRest kayneRestConverter(JsonNode node){
        KanyeRest joke = new KanyeRest();
        try {
            joke = objectMapper.treeToValue(node,KanyeRest.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("An error occurred while converting from JSON to JAVA object",e);
        }
        return joke;
    }

    public ChuckNorrisJoke chuckNorrisConverter(JsonNode node){
        ChuckNorrisJoke joke = new ChuckNorrisJoke();
        try{
            joke = objectMapper.treeToValue(node, ChuckNorrisJoke.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("An error occurred while converting from JSON to JAVA object",e);
        }
        return joke;
    }

    public WhatTrumpThinks whatTrumpThinksConverter(JsonNode node){
        WhatTrumpThinks joke = new WhatTrumpThinks();
        try{
            joke = objectMapper.treeToValue(node,WhatTrumpThinks.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("An error occurred while converting from JSON to JAVA object",e);
        }
        return joke;
    }

    public ProgramingJoke programingJokeConverter(JsonNode node){
        ProgramingJoke joke = new ProgramingJoke();
        try{
            joke = objectMapper.treeToValue(node,ProgramingJoke.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("An error occurred while converting from JSON to JAVA object",e);
        }
        return joke;
        }

    public GeekJokes geekJokeConverter(JsonNode node) {
        GeekJokes joke = new GeekJokes();
        try{
            joke = objectMapper.treeToValue(node,GeekJokes.class);
        } catch (JsonProcessingException e){
            throw new RuntimeException("An error occurred while converting from JSON to JAVA object",e);
        }

    return joke;}

    public RandomJoke randomJokeConverter(JsonNode node){
        RandomJoke joke = new RandomJoke();
        try {
            joke = objectMapper.treeToValue(node, RandomJoke.class);
        } catch (JsonProcessingException e){
            throw new RuntimeException("An error occurred while converting from JSON to JAVA object",e);
        }
        return joke;
    }

}



