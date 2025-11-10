package cz.ivosahlik.mapper;

import cz.ivosahlik.dto.MovieDto;
import cz.ivosahlik.entity.Movie;

public class EntityDtoMapper {

    public static MovieDto toDto(Movie movie){
        return new MovieDto(
                movie.getId(),
                movie.getTitle(),
                movie.getReleaseYear(),
                movie.getGenre()
        );
    }

}
