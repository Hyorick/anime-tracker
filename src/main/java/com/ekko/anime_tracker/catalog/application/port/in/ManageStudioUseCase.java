package com.ekko.anime_tracker.catalog.application.port.in;

import com.ekko.anime_tracker.catalog.adapter.out.persistence.entity.StudioEntity;

public interface ManageStudioUseCase {

  StudioEntity resolveStudio(String name);
}
