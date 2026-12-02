package com.ohgiraffers.level02.normal.movie;

import com.ohgiraffers.level02.normal.movie.model.Genre;
import com.ohgiraffers.level02.normal.movie.model.dto.MovieDTO;

import java.util.List;

import static com.ohgiraffers.level02.normal.movie.model.Genre.*;

public class Application {
    public static void main(String[] args) {
        List<MovieDTO> movies = List.of(new MovieDTO("질주하는 밤",ACTION, 8.1, 3200000),
                new MovieDTO("엉뚱한 이웃", COMEDY, 7.9, 1500000),
                new MovieDTO("겨울 편지", DRAMA, 9.2, 2600000),
                new MovieDTO("마지막 임무", ACTION, 7.6, 2800000),
                new MovieDTO("웃음 배달부", COMEDY, 8.4, 2100000),
                new MovieDTO("작은 정원", DRAMA, 8.8, 1900000));

        for (Genre genre : Genre.values()){
            long count = movies.stream().filter(m -> m.getGenre() == genre).count();
            int total = movies.stream().filter(m -> m.getGenre() == genre).mapToInt(MovieDTO::getAudience).sum();
            System.out.println(genre.getLabel() + " : " + count + "편, 관객 " + total + "명");
        }

        MovieDTO bestMovie = movies.stream().reduce((a,b) -> a.getRating() >= b.getRating() ? a:b).get();
        System.out.println("최고 평점 : " + bestMovie.getTitle() + " (" + bestMovie.getRating() + ")");


    }
}
