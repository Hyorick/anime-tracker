package com.ekko.anime_tracker.catalog.application.port.in;

import com.ekko.anime_tracker.catalog.adapter.out.persistence.entity.GenreEntity;
import java.util.List;

public interface ManageGenreUseCase {

  List<GenreEntity> resolveGenres(List<String> names);
}
