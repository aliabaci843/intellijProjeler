package gameproject.util;

import java.util.ArrayList;
import java.util.List;

public class ScoreBoard<T>{
    private List<T> scores = new ArrayList();

    public void addScore(T score) {
        scores.add(score);
    }
    public List<T> getScores() {
        return scores;
    }
    public void printScores() {
        scores.forEach(System.out::println);
    }
}
