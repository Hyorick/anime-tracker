package com.ekko.anime_tracker.catalog.adapter.in.web.mapper.request;

public interface RequestMapper<D, R> {

  D toDomain(R request);
}
