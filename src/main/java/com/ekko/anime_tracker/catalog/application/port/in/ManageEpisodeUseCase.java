package com.ekko.anime_tracker.catalog.application.port.in;

import com.ekko.anime_tracker.catalog.adapter.in.web.request.CreateEpisodeRequest;
import com.ekko.anime_tracker.catalog.adapter.in.web.request.PatchEpisodeRequest;
import com.ekko.anime_tracker.catalog.adapter.in.web.request.UpdateEpisodeRequest;

public interface ManageEpisodeUseCase {
  void addEpisode(Long animeId, Long seasonId, CreateEpisodeRequest request);

  void patchEpisode(Long animeId, Long seasonId, Long episodeId, PatchEpisodeRequest request);

  void updateEpisode(Long animeId, Long seasonId, Long episodeId, UpdateEpisodeRequest request);

  void removeEpisode(Long animeId, Long seasonId, Long episodeId);
}
