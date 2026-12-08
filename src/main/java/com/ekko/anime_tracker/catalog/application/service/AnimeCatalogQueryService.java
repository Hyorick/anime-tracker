package com.ekko.anime_tracker.catalog.application.service;

import com.ekko.anime_tracker.catalog.adapter.in.web.response.AnimeSummaryResponse;
import com.ekko.anime_tracker.catalog.adapter.out.persistence.repository.AnimeSpecification;
import com.ekko.anime_tracker.catalog.application.port.in.AnimeCatalogQueryUseCase;
import com.ekko.anime_tracker.catalog.application.port.out.AnimeRepository;
import com.ekko.anime_tracker.catalog.domain.Anime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
class AnimeCatalogQueryService implements AnimeCatalogQueryUseCase {
  private final AnimeRepository animeRepository;

  public AnimeCatalogQueryService(AnimeRepository animeRepository) {
    this.animeRepository = animeRepository;
  }

  @Override
  public Page<Anime> search(String title, String genre, String studio, Pageable pageable) {
    return animeRepository.findAll(AnimeSpecification.filter(title, genre, studio), pageable);
  }

  @Override
  public Optional<Anime> getAnimeDetails(Long animeId) {
    return animeRepository.findById(animeId);
  }

  @Override
  public List<Anime> searchByGenreName(String genre) {
    return animeRepository.findByGenreName(genre);
  }

  @Override
  public List<Anime> searchByStudioName(String studio) {
    return animeRepository.findByStudioName(studio);
  }

  @Override
  public List<AnimeSummaryResponse> browseSeasonalAnime(Integer year, String season) {
    return List.of();
  }

  @Override
  public List<Anime> getAllAnimes() {
    return animeRepository.findAll();
  }

  @Override
  public Page<Anime> getAllAnimes(Pageable pageable) {
    return animeRepository.findAll(pageable);
  }

  //  public List<Anime> browseSeasonal(...) {}
}
