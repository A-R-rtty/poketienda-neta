package com.poketienda.poketienda.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.poketienda.poketienda.model.Pokemon;
import com.poketienda.poketienda.repository.PokemonRepository;

@Service
public class PokemonService {
    @Autowired
    private PokemonRepository pokemonRepository;

    //Obtener todos los pokemones
    public List<Pokemon> getPokemones1() {
        return pokemonRepository.findAll();
    }

    // Obtener pokemones activos
    public List<Pokemon> getPokemones() {
        return pokemonRepository.findByActivoTrue();
    }

    // Guardar un nuevo pokemon
    public Pokemon savePokemon(Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    // Obtener pokemon por ID
    public Pokemon getPokemonById(int id) {
        return pokemonRepository.findById(id).orElse(null);
    }

    // Actualizar pokemon existente
    public Pokemon updatePokemon(Pokemon pokemon) {
        Pokemon pokemonExistente = pokemonRepository.findById(pokemon.getId()).orElseThrow();
        pokemonExistente.setNombre(pokemon.getNombre());
        pokemonExistente.setApodo(pokemon.getApodo());
        pokemonExistente.setTipo(pokemon.getTipo());
        return pokemonRepository.save(pokemonExistente);
    }
}