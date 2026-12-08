package com.ekko.anime_tracker.catalog.application.port.in;

import com.ekko.anime_tracker.catalog.adapter.in.web.request.CreateSeasonRequest;
import com.ekko.anime_tracker.catalog.adapter.in.web.request.PatchSeasonRequest;
import com.ekko.anime_tracker.catalog.adapter.in.web.request.UpdateSeasonRequest;

public interface ManageSeasonUseCase {
  void addSeason(Long animeId, CreateSeasonRequest request);

  void patchSeason(Long animeId, Long seasonId, PatchSeasonRequest request);

  void updateSeason(Long animeId, Long seasonId, UpdateSeasonRequest request);

  void removeSeason(Long animeId, Long seasonId);
}
