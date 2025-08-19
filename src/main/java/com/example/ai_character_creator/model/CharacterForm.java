package com.example.ai_character_creator.model;


import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class CharacterForm {

    @NotBlank(message = "{name.required}")
    @Size(min = 3, max = 40, message = "{name.size}")
    private String name;

    @NotNull(message = "{species.required}")
    private Species species;

    @NotNull(message = "{startingLevel.required}")
    @Min(value = 1, message = "{startingLevel.range}")
    @Max(value = 100, message = "{startingLevel.range}")
    private Integer startingLevel;

    @NotBlank(message = "{specialAbility.required}")
    @Size(max = 60, message = "{specialAbility.size}")
    private String specialAbility;

    @Size(max = 280, message = "{bio.size}")
    private String bio; // opcional

    @NotNull(message = "{creationDate.required}")
    @PastOrPresent(message = "{creationDate.pastOrPresent}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate creationDate;

    // getters e setters
    // — pode gerar automaticamente no IntelliJ (Code → Generate → Getter/Setter)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Species getSpecies() { return species; }
    public void setSpecies(Species species) { this.species = species; }
    public Integer getStartingLevel() { return startingLevel; }
    public void setStartingLevel(Integer startingLevel) { this.startingLevel = startingLevel; }
    public String getSpecialAbility() { return specialAbility; }
    public void setSpecialAbility(String specialAbility) { this.specialAbility = specialAbility; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public LocalDate getCreationDate() { return creationDate; }
    public void setCreationDate(LocalDate creationDate) { this.creationDate = creationDate; }
}
