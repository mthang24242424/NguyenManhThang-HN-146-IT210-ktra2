package com.example.artworkmanagement.controller;

import com.example.artworkmanagement.entity.Artwork;
import com.example.artworkmanagement.service.ArtworkService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/artworks")
public class ArtworkController {

    private static final int PAGE_SIZE = 5;

    private final ArtworkService artworkService;

    @Autowired
    public ArtworkController(ArtworkService artworkService) {
        this.artworkService = artworkService;
    }

    @GetMapping
    public String listArtworks(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Artwork> artworkPage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            artworkPage = artworkService.searchArtworks(keyword.trim(), page, PAGE_SIZE);
        } else {
            artworkPage = artworkService.getAllArtworks(page, PAGE_SIZE);
        }

        model.addAttribute("artworkPage", artworkPage);
        model.addAttribute("artworks", artworkPage.getContent());
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", artworkPage.getTotalPages());
        model.addAttribute("totalElements", artworkPage.getTotalElements());

        return "artworks/list";
    }

    // ===== CREATE =====
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("artwork", new Artwork());
        model.addAttribute("formAction", "Thêm mới");
        return "artworks/form";
    }

    @PostMapping("/save")
    public String saveArtwork(
            @Valid @ModelAttribute("artwork") Artwork artwork,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", artwork.getId() == null ? "Thêm mới" : "Cập nhật");
            return "artworks/form";
        }

        artworkService.save(artwork);
        return "redirect:/artworks";
    }

    // ===== UPDATE =====
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Artwork artwork = artworkService.findById(id);
        model.addAttribute("artwork", artwork);
        model.addAttribute("formAction", "Cập nhật");
        return "artworks/form";
    }

    // ===== DELETE =====
    @PostMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable Long id) {
        artworkService.deleteById(id);
        return "redirect:/artworks";
    }
}