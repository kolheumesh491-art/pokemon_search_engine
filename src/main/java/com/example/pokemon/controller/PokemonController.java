package com.example.pokemon.controller;

import com.example.pokemon.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    @Autowired
    private PokemonService pokemonService;

    @GetMapping("/{name}")
    public String getPokemon(@PathVariable String name) {

        return pokemonService.getPokemon(name);
    }
}
