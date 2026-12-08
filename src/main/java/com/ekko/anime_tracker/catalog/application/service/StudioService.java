package com.ekko.anime_tracker.catalog.application.service;

import com.ekko.anime_tracker.catalog.adapter.out.persistence.entity.StudioEntity;
import com.ekko.anime_tracker.catalog.adapter.out.persistence.repository.SpringDataStudioRepository;
import com.ekko.anime_tracker.catalog.application.port.in.ManageStudioUseCase;
import org.springframework.stereotype.Service;

@Service
class StudioService implements ManageStudioUseCase {

  private final SpringDataStudioRepository repository;

  public StudioService(SpringDataStudioRepository repository) {
    this.repository = repository;
  }

  @Override
  public StudioEntity resolveStudio(String name) {

    return repository
        .findByName(name)
        .orElseGet(
            () -> {
              StudioEntity studio = new StudioEntity();
              studio.setName(name);
              return repository.save(studio);
            });
  }
}
