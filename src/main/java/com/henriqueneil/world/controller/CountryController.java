package com.henriqueneil.world.controller;

import com.henriqueneil.world.model.Country;
import com.henriqueneil.world.model.State;
import com.henriqueneil.world.service.CountryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/countries")
public class CountryController {

    private final CountryService service;

    @PostMapping
    public ResponseEntity<Country> addCountry(@RequestBody Country country) {
        return ResponseEntity.ok().body(this.service.addCountry(country));
    }

    @GetMapping("/bulk-load")
    public ResponseEntity<List<Country>> loadCountries() {
        return ResponseEntity.ok().body(this.service.loadCountries());
    }

    @GetMapping("/{code}")
    public ResponseEntity<Country> getCountry(@PathVariable("code") String code) {
        return ResponseEntity.ok().body(this.service.getCountry(code));
    }

    @GetMapping
    public ResponseEntity<List<Country>> findAllCountries(final @RequestParam Map<String, String> parameters) {
        return ResponseEntity.ok().body(this.service.findAllCountries(parameters));
    }

    @GetMapping("/{code}/states")
    public ResponseEntity<List<State>> getStates(@PathVariable("code") String code) {
        return ResponseEntity.ok().body(this.service.getCountry(code).getStates());
    }
}
