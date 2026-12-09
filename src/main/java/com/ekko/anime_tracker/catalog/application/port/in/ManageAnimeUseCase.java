package com.ekko.anime_tracker.catalog.application.port.in;

import com.ekko.anime_tracker.catalog.adapter.in.web.request.*;
import com.ekko.anime_tracker.catalog.domain.Anime;

public interface ManageAnimeUseCase {
  Anime createAnime(CreateAnimeRequest request);

  void patchAnime(Long animeId, PatchAnimeRequest request);

  void updateAnime(Long animeId, UpdateAnimeRequest request);

  void removeAnime(Long animeId);
}
