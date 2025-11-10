package cz.ivosahlik.dto;

import cz.ivosahlik.domain.Genre;

public record MovieDto(Integer id,
                       String title,
                       Integer releaseYear,
                       Genre genre) {
}
