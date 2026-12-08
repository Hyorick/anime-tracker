package com.ekko.anime_tracker.catalog.adapter.out.persistence.repository;

import com.ekko.anime_tracker.catalog.adapter.out.persistence.entity.StudioEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataStudioRepository extends JpaRepository<StudioEntity, Long> {

  Optional<StudioEntity> findByName(String name);
}
