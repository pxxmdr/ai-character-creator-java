package com.example.ai_character_creator.web;


import com.example.ai_character_creator.model.CharacterForm;
import com.example.ai_character_creator.model.Species;
import com.example.ai_character_creator.repo.CharacterRepo;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/characters")
public class CharacterController {

    private final CharacterRepo repo;

    public CharacterController(CharacterRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", repo.findAll());
        return "characters/list";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("characterForm", new CharacterForm());
        model.addAttribute("speciesValues", Species.values());
        return "characters/new";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("characterForm") CharacterForm form,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("speciesValues", Species.values());
            return "characters/new";
        }
        repo.save(form);
        return "redirect:/characters";
    }
}
