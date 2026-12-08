package com.ekko.anime_tracker.catalog.adapter.in.web;

import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.response.AnimeResponseMapper;
import com.ekko.anime_tracker.catalog.adapter.in.web.request.*;
import com.ekko.anime_tracker.catalog.adapter.in.web.response.AnimeResponse;
import com.ekko.anime_tracker.catalog.application.port.in.ManageAnimeUseCase;
import com.ekko.anime_tracker.catalog.application.port.in.ManageEpisodeUseCase;
import com.ekko.anime_tracker.catalog.application.port.in.ManageSeasonUseCase;
import com.ekko.anime_tracker.catalog.domain.Anime;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/catalog")
public class CatalogCommandController {

  private final ManageAnimeUseCase animeService;
  private final ManageSeasonUseCase seasonService;
  private final ManageEpisodeUseCase episodeService;
  private final AnimeResponseMapper animeResponseMapper;

  public CatalogCommandController(
      ManageAnimeUseCase animeService,
      ManageSeasonUseCase seasonService,
      ManageEpisodeUseCase episodeService,
      AnimeResponseMapper animeResponseMapper) {
    this.animeService = animeService;
    this.seasonService = seasonService;
    this.episodeService = episodeService;
    this.animeResponseMapper = animeResponseMapper;
  }

  // ==========================
  // Anime
  // ==========================

  @PostMapping("/animes")
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<AnimeResponse> createAnime(@Valid @RequestBody CreateAnimeRequest request) {
    Anime anime = animeService.createAnime(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(animeResponseMapper.toResponse(anime));
  }

  @PatchMapping("/animes/{animeId}")
  public ResponseEntity<String> patchAnime(
      @PathVariable Long animeId, @Valid @RequestBody PatchAnimeRequest request) {

    animeService.patchAnime(animeId, request);
    return ResponseEntity.ok("Anime id %d patched successfully".formatted(animeId));
  }

  @PutMapping("/animes/{animeId}")
  public ResponseEntity<String> updateAnime(
      @PathVariable Long animeId, @Valid @RequestBody UpdateAnimeRequest request) {

    animeService.updateAnime(animeId, request);
    return ResponseEntity.ok("Anime id %d updated successfully".formatted(animeId));
  }

  @DeleteMapping("/animes/{animeId}")
  public ResponseEntity<String> deleteAnime(@PathVariable Long animeId) {
    animeService.removeAnime(animeId);
    return ResponseEntity.ok("Anime deleted successfully");
  }

  // ==========================
  // Seasons
  // ==========================

  @PostMapping("/animes/{animeId}/seasons")
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<String> addSeason(
      @PathVariable Long animeId, @Valid @RequestBody CreateSeasonRequest request) {

    seasonService.addSeason(animeId, request);
    return ResponseEntity.status(HttpStatus.CREATED)
        .body("Season '%s' added successfully in Anime id %d".formatted(request.title(), animeId));
  }

  @PatchMapping("/animes/{animeId}/seasons/{seasonId}")
  public ResponseEntity<String> patchSeason(
      @PathVariable Long animeId,
      @PathVariable Long seasonId,
      @Valid @RequestBody PatchSeasonRequest request) {

    seasonService.patchSeason(animeId, seasonId, request);
    return ResponseEntity.ok(
        "Season id %d patched successfully in Anime id %d".formatted(seasonId, animeId));
  }

  @PutMapping("/animes/{animeId}/seasons/{seasonId}")
  public ResponseEntity<String> updateSeason(
      @PathVariable Long animeId,
      @PathVariable Long seasonId,
      @Valid @RequestBody UpdateSeasonRequest request) {

    seasonService.updateSeason(animeId, seasonId, request);
    return ResponseEntity.ok(
        "Season id %d updated successfully in Anime id %d".formatted(seasonId, animeId));
  }

  @DeleteMapping("/animes/{animeId}/seasons/{seasonId}")
  public ResponseEntity<String> deleteSeason(
      @PathVariable Long animeId, @PathVariable Long seasonId) {

    seasonService.removeSeason(animeId, seasonId);
    return ResponseEntity.ok(
        "Season id %d deleted successfully from Anime id %d".formatted(seasonId, animeId));
  }

  // ==========================
  // Episodes
  // ==========================

  @PostMapping("/animes/{animeId}/seasons/{seasonId}/episodes")
  @ResponseStatus(HttpStatus.CREATED)
  public ResponseEntity<String> addEpisode(
      @PathVariable Long animeId,
      @PathVariable Long seasonId,
      @Valid @RequestBody CreateEpisodeRequest request) {

    episodeService.addEpisode(animeId, seasonId, request);
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(
            "Episode '%s' added successfully in Season id %d of Anime id %d"
                .formatted(request.title(), seasonId, animeId));
  }

  @PatchMapping("/animes/{animeId}/seasons/{seasonId}/episodes/{episodeId}")
  public ResponseEntity<String> patchEpisode(
      @PathVariable Long animeId,
      @PathVariable Long seasonId,
      @PathVariable Long episodeId,
      @Valid @RequestBody PatchEpisodeRequest request) {

    episodeService.patchEpisode(animeId, seasonId, episodeId, request);
    return ResponseEntity.ok(
        "Episode id %d patched successfully in Season id %d of Anime id %d"
            .formatted(episodeId, seasonId, animeId));
  }

  @PutMapping("/animes/{animeId}/seasons/{seasonId}/episodes/{episodeId}")
  public ResponseEntity<String> updateEpisode(
      @PathVariable Long animeId,
      @PathVariable Long seasonId,
      @PathVariable Long episodeId,
      @Valid @RequestBody UpdateEpisodeRequest request) {

    episodeService.updateEpisode(animeId, seasonId, episodeId, request);
    return ResponseEntity.ok(
        "Episode id %d updated successfully in Season id %d of Anime id %d"
            .formatted(episodeId, seasonId, animeId));
  }

  @DeleteMapping("/animes/{animeId}/seasons/{seasonId}/episodes/{episodeId}")
  public ResponseEntity<String> deleteEpisode(
      @PathVariable Long animeId, @PathVariable Long seasonId, @PathVariable Long episodeId) {

    episodeService.removeEpisode(animeId, seasonId, episodeId);
    return ResponseEntity.ok(
        "Episode id %d deleted successfully in Season id %d of Anime id %d"
            .formatted(episodeId, seasonId, animeId));
  }
}
