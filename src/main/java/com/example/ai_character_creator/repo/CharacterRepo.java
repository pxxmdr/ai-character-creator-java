package com.example.ai_character_creator.repo;


import com.example.ai_character_creator.model.CharacterForm;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class CharacterRepo {
    private final List<CharacterForm> storage = new ArrayList<>();

    public void save(CharacterForm c) { storage.add(c); }
    public List<CharacterForm> findAll() { return Collections.unmodifiableList(storage); }
}
