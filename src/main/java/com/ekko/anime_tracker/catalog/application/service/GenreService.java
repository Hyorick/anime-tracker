package com.ekko.anime_tracker.catalog.application.service;

import com.ekko.anime_tracker.catalog.adapter.out.persistence.entity.GenreEntity;
import com.ekko.anime_tracker.catalog.adapter.out.persistence.repository.SpringDataGenreRepository;
import com.ekko.anime_tracker.catalog.application.port.in.ManageGenreUseCase;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
class GenreService implements ManageGenreUseCase {
  private final SpringDataGenreRepository repository;

  public GenreService(SpringDataGenreRepository repository) {
    this.repository = repository;
  }

  @Override
  public List<GenreEntity> resolveGenres(List<String> names) {

    return names.stream()
        .map(
            name ->
                repository
                    .findByName(name)
                    .orElseGet(
                        () -> {
                          GenreEntity genre = new GenreEntity();
                          genre.setName(name);
                          return repository.save(genre);
                        }))
        .toList();
  }
}
