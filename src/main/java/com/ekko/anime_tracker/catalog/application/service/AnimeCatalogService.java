package com.ekko.anime_tracker.catalog.application.service;

import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request.AnimeRequestMapper;
import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request.EpisodeRequestMapper;
import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request.SeasonRequestMapper;
import com.ekko.anime_tracker.catalog.adapter.in.web.request.*;
import com.ekko.anime_tracker.catalog.application.ResourceNotFoundException;
import com.ekko.anime_tracker.catalog.application.port.in.ManageAnimeUseCase;
import com.ekko.anime_tracker.catalog.application.port.in.ManageEpisodeUseCase;
import com.ekko.anime_tracker.catalog.application.port.in.ManageSeasonUseCase;
import com.ekko.anime_tracker.catalog.application.port.out.AnimeRepository;
import com.ekko.anime_tracker.catalog.domain.Anime;
import com.ekko.anime_tracker.catalog.domain.Episode;
import com.ekko.anime_tracker.catalog.domain.Season;
import org.springframework.transaction.support.TransactionOperations;

public class AnimeCatalogService
    implements ManageAnimeUseCase, ManageSeasonUseCase, ManageEpisodeUseCase {

  private final AnimeRepository animeRepository;
  private final TransactionOperations transaction;
  private final AnimeRequestMapper animeRequestMapper;
  private final SeasonRequestMapper seasonRequestMapper;
  private final EpisodeRequestMapper episodeRequestMapper;

  private static final String ANIME_NOT_FOUND = "Anime with id %d not found";
  private static final String SEASON_NOT_FOUND_IN_ANIME =
      "Season with id %d not found in anime '%s'";

  public AnimeCatalogService(
      AnimeRepository animeRepository,
      TransactionOperations transaction,
      AnimeRequestMapper animeRequestMapper,
      SeasonRequestMapper seasonRequestMapper,
      EpisodeRequestMapper episodeRequestMapper) {
    this.animeRepository = animeRepository;
    this.transaction = transaction;
    this.animeRequestMapper = animeRequestMapper;
    this.seasonRequestMapper = seasonRequestMapper;
    this.episodeRequestMapper = episodeRequestMapper;
  }

  // ==========================
  // Anime
  // ==========================

  public Anime createAnime(CreateAnimeRequest request) {
    return transaction.execute(
        status -> animeRepository.save(animeRequestMapper.toDomain(request)));
  }

  @Override
  public void patchAnime(Long animeId, PatchAnimeRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          animeRequestMapper.patchAnime(request, anime);

          animeRepository.save(anime);
        });
  }

  @Override
  public void updateAnime(Long animeId, UpdateAnimeRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          animeRequestMapper.updateAnime(request, anime);

          animeRepository.save(anime);
        });
  }

  @Override
  public void removeAnime(Long animeId) {
    transaction.executeWithoutResult(
        status -> {
          if (!animeRepository.exists(animeId)) {
            throw new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId));
          }

          animeRepository.deleteById(animeId);
        });
  }

  // ==========================
  // Season
  // ==========================

  @Override
  public void addSeason(Long animeId, CreateSeasonRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));
          anime.getSeasons().add(seasonRequestMapper.toDomain(request));

          animeRepository.save(anime);
        });
  }

  @Override
  public void patchSeason(Long animeId, Long seasonId, PatchSeasonRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          Season season =
              anime.getSeasons().stream()
                  .filter(s -> s.getId().equals(seasonId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              SEASON_NOT_FOUND_IN_ANIME.formatted(seasonId, anime.getTitle())));

          seasonRequestMapper.patchSeason(request, season);

          animeRepository.save(anime);
        });
  }

  @Override
  public void updateSeason(Long animeId, Long seasonId, UpdateSeasonRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          Season season =
              anime.getSeasons().stream()
                  .filter(s -> s.getId().equals(seasonId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              SEASON_NOT_FOUND_IN_ANIME.formatted(seasonId, anime.getTitle())));

          seasonRequestMapper.updateSeason(request, season);

          // manually replacing the episodes collection with the ones from the request
          season.getEpisodes().clear();

          season
              .getEpisodes()
              .addAll(request.episodes().stream().map(episodeRequestMapper::toDomain).toList());

          animeRepository.save(anime);
        });
  }

  @Override
  public void removeSeason(Long animeId, Long seasonId) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          boolean removed = anime.getSeasons().removeIf(season -> season.getId().equals(seasonId));

          if (!removed) {
            throw new ResourceNotFoundException(
                "Season id %d not found in %s".formatted(seasonId, anime.getTitle()));
          }

          animeRepository.save(anime);
        });
  }

  // ==========================
  // Episode
  // ==========================

  @Override
  public void addEpisode(Long animeId, Long seasonId, CreateEpisodeRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          Season season =
              anime.getSeasons().stream()
                  .filter(s -> s.getId().equals(seasonId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              SEASON_NOT_FOUND_IN_ANIME.formatted(seasonId, anime.getTitle())));
          season.getEpisodes().add(episodeRequestMapper.toDomain(request));

          animeRepository.save(anime);
        });
  }

  @Override
  public void patchEpisode(
      Long animeId, Long seasonId, Long episodeId, PatchEpisodeRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          Season season =
              anime.getSeasons().stream()
                  .filter(s -> s.getId().equals(seasonId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              SEASON_NOT_FOUND_IN_ANIME.formatted(seasonId, anime.getTitle())));

          Episode episode =
              season.getEpisodes().stream()
                  .filter(e -> e.getId().equals(episodeId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              "Episode with id %d not found in season %d"
                                  .formatted(episodeId, seasonId)));

          episodeRequestMapper.patchEpisode(request, episode);

          animeRepository.save(anime);
        });
  }

  @Override
  public void updateEpisode(
      Long animeId, Long seasonId, Long episodeId, UpdateEpisodeRequest request) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          Season season =
              anime.getSeasons().stream()
                  .filter(s -> s.getId().equals(seasonId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              SEASON_NOT_FOUND_IN_ANIME.formatted(seasonId, anime.getTitle())));

          Episode episode =
              season.getEpisodes().stream()
                  .filter(e -> e.getId().equals(episodeId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              "Episode with id %d not found in season %d"
                                  .formatted(episodeId, seasonId)));

          episodeRequestMapper.updateEpisode(request, episode);

          animeRepository.save(anime);
        });
  }

  @Override
  public void removeEpisode(Long animeId, Long seasonId, Long episodeId) {
    transaction.executeWithoutResult(
        status -> {
          Anime anime =
              animeRepository
                  .findById(animeId)
                  .orElseThrow(
                      () -> new ResourceNotFoundException(ANIME_NOT_FOUND.formatted(animeId)));

          Season season =
              anime.getSeasons().stream()
                  .filter(s -> s.getId().equals(seasonId))
                  .findFirst()
                  .orElseThrow(
                      () ->
                          new ResourceNotFoundException(
                              SEASON_NOT_FOUND_IN_ANIME.formatted(seasonId, anime.getTitle())));

          boolean removed =
              season.getEpisodes().removeIf(episode -> episode.getId().equals(episodeId));

          if (!removed) {
            throw new ResourceNotFoundException(
                "Episode with id %d not found in season '%s' from anime '%s'"
                    .formatted(episodeId, season.getTitle(), anime.getTitle()));
          }

          animeRepository.save(anime);
        });
  }
}
