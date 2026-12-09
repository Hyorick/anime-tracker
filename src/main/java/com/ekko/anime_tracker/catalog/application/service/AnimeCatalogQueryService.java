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
import org.springframework.transaction.support.TransactionOperations;

public class AnimeCatalogQueryService implements AnimeCatalogQueryUseCase {
  private final AnimeRepository animeRepository;
  private final TransactionOperations readOnlyTransaction;

  public AnimeCatalogQueryService(
      AnimeRepository animeRepository, TransactionOperations readOnlyTransaction) {
    this.animeRepository = animeRepository;
    this.readOnlyTransaction = readOnlyTransaction;
  }

  @Override
  public Page<Anime> search(String title, String genre, String studio, Pageable pageable) {
    return readOnlyTransaction.execute(
        status ->
            animeRepository.findAll(AnimeSpecification.filter(title, genre, studio), pageable));
  }

  @Override
  public Optional<Anime> getAnimeDetails(Long animeId) {
    return readOnlyTransaction.execute(status -> animeRepository.findById(animeId));
  }

  @Override
  public List<Anime> searchByGenreName(String genre) {
    return readOnlyTransaction.execute(status -> animeRepository.findByGenreName(genre));
  }

  @Override
  public List<Anime> searchByStudioName(String studio) {
    return readOnlyTransaction.execute(status -> animeRepository.findByStudioName(studio));
  }

  @Override
  public List<AnimeSummaryResponse> browseSeasonalAnime(Integer year, String season) {
    return readOnlyTransaction.execute(status -> List.of());
  }

  @Override
  public List<Anime> getAllAnimes() {
    return readOnlyTransaction.execute(status -> animeRepository.findAll());
  }

  @Override
  public Page<Anime> getAllAnimes(Pageable pageable) {
    return readOnlyTransaction.execute(status -> animeRepository.findAll(pageable));
  }

  //  public List<Anime> browseSeasonal(...) {}
}
