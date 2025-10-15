package Modulo1;

import java.time.LocalDate;

public class Movie {
        String name;
        LocalDate releaseDate;
        boolean includedInPlan;
        double scoreSum;
        double averageScore;
        int totalReviews;
        int timeDuration;

        void showMovieDetails(){
            System.out.println("""
                    Movie name: %s
                    Release date: %s
                    """.formatted(name, releaseDate)
            );
        }

        void newReview(double score){
            scoreSum += score;
            totalReviews++;
            averageScore = scoreSum/totalReviews;
        }

        void showScore(){
            System.out.println("Avaliação media do filme: " + averageScore);
        }
}
