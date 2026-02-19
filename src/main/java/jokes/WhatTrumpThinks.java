package jokes;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WhatTrumpThinks extends Joke{
    String joke;

    @Override
    public String toString() {
        return "What Trump Thinks joke: " + joke;
    }
    public void printJoke(){
        System.out.println(this.toString());
    }
}
