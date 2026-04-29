package com.example.artworkmanagement.service;

import com.example.artworkmanagement.entity.Artwork;
import com.example.artworkmanagement.repository.ArtworkRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ArtworkServiceImpl implements ArtworkService {

    private final ArtworkRepository artworkRepository;

    @Autowired
    public ArtworkServiceImpl(ArtworkRepository artworkRepository) {
        this.artworkRepository = artworkRepository;
    }

    @PostConstruct
    public void seedData() {
        if (artworkRepository.count() == 0) {
            List<Artwork> artworks = List.of(
                    new Artwork(null, "Mona Lisa", "DaVinci", LocalDate.of(1506, 1, 1)),
                    new Artwork(null, "The Starry Night", "VanGogh", LocalDate.of(1889, 6, 1)),
                    new Artwork(null, "The Persistence of Memory", "Dali", LocalDate.of(1931, 1, 1)),
                    new Artwork(null, "Girl with a Pearl Earring", "Vermeer", LocalDate.of(1665, 1, 1)),
                    new Artwork(null, "The Birth of Venus", "Botticelli", LocalDate.of(1485, 1, 1)),
                    new Artwork(null, "The Last Supper", "DaVinci", LocalDate.of(1498, 1, 1)),
                    new Artwork(null, "Guernica", "Picasso", LocalDate.of(1937, 6, 4)),
                    new Artwork(null, "The Scream", "Munch", LocalDate.of(1893, 1, 1)),
                    new Artwork(null, "Sunflowers", "VanGogh", LocalDate.of(1888, 8, 1)),
                    new Artwork(null, "Water Lilies", "Monet", LocalDate.of(1906, 1, 1)),
                    new Artwork(null, "The Night Watch", "Rembrandt", LocalDate.of(1642, 1, 1)),
                    new Artwork(null, "American Gothic", "Grant", LocalDate.of(1930, 1, 1))
            );
            artworkRepository.saveAll(artworks);
        }
    }

    @Override
    public Page<Artwork> getAllArtworks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return artworkRepository.findAll(pageable);
    }

    @Override
    public Page<Artwork> searchArtworks(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return artworkRepository.searchByTitleOrArtist(keyword, pageable);
    }

    @Override
    public Artwork findById(Long id) {
        return artworkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tác phẩm với id: " + id));
    }

    @Override
    public Artwork save(Artwork artwork) {
        return artworkRepository.save(artwork);
    }

    @Override
    public void deleteById(Long id) {
        artworkRepository.deleteById(id);
    }
}
