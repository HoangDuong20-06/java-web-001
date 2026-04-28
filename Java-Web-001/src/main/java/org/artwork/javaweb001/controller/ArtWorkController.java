package org.artwork.javaweb001.controller;

import jakarta.validation.Valid;
import org.artwork.javaweb001.modal.ArtWork;
import org.artwork.javaweb001.repository.ArtWorkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/listArtWork")
public class ArtWorkController {

    @Autowired
    private ArtWorkRepository artWorkRepository;

    @GetMapping
    public String artWorkList(Model model) {
        model.addAttribute("artworks", artWorkRepository.findAll());
        if (!model.containsAttribute("artwork")) {
            model.addAttribute("artwork", new ArtWork());
        }
        return "ArtworkList";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("artwork") ArtWork artWork,
                       BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("artworks", artWorkRepository.findAll());
            return "ArtworkList";
        }
        artWorkRepository.save(artWork);
        redirectAttributes.addFlashAttribute("message", "Thao tác thành công");
        return "redirect:/listArtWork";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        ArtWork artWork = artWorkRepository.findById(id).orElse(new ArtWork());
        model.addAttribute("artworks", artWorkRepository.findAll());
        model.addAttribute("artwork", artWork);
        return "ArtworkList";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        if (artWorkRepository.existsById(id)) {
            artWorkRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Xóa thành công");
        } else {
            redirectAttributes.addFlashAttribute("message", "Tác phẩm không tồn tại");
        }
        return "redirect:/listArtWork";
    }
}
