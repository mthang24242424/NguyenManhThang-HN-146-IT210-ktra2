package com.example.artworkmanagement.service;

import com.example.artworkmanagement.entity.Artwork;
import org.springframework.data.domain.Page;

public interface ArtworkService {

    Page<Artwork> getAllArtworks(int page, int size);

    Page<Artwork> searchArtworks(String keyword, int page, int size);

    Artwork findById(Long id);

    Artwork save(Artwork artwork);

    void deleteById(Long id);
}