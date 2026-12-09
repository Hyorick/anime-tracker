package com.ekko.anime_tracker.catalog.config;

import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request.AnimeRequestMapper;
import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request.EpisodeRequestMapper;
import com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request.SeasonRequestMapper;
import com.ekko.anime_tracker.catalog.application.port.out.AnimeRepository;
import com.ekko.anime_tracker.catalog.application.service.AnimeCatalogQueryService;
import com.ekko.anime_tracker.catalog.application.service.AnimeCatalogService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionOperations;
import org.springframework.transaction.support.TransactionTemplate;

@Configuration(proxyBeanMethods = false)
public class ApplicationConfig {

  @Bean
  public TransactionOperations transactionOperations(
      PlatformTransactionManager transactionManager) {
    return new TransactionTemplate(transactionManager);
  }

  @Bean
  public TransactionOperations readOnlyTransactionOperations(
      PlatformTransactionManager transactionManager) {
    TransactionTemplate template = new TransactionTemplate(transactionManager);
    template.setReadOnly(true);
    return template;
  }

  @Bean
  public AnimeCatalogService animeCatalogService(
      AnimeRepository animeRepository,
      @Qualifier("transactionOperations") TransactionOperations transaction,
      AnimeRequestMapper animeRequestMapper,
      SeasonRequestMapper seasonRequestMapper,
      EpisodeRequestMapper episodeRequestMapper) {

    return new AnimeCatalogService(
        animeRepository,
        transaction,
        animeRequestMapper,
        seasonRequestMapper,
        episodeRequestMapper);
  }

  @Bean
  public AnimeCatalogQueryService animeCatalogQueryService(
      AnimeRepository animeRepository,
      @Qualifier("readOnlyTransactionOperations") TransactionOperations readOnlyTransaction) {

    return new AnimeCatalogQueryService(animeRepository, readOnlyTransaction);
  }
}
