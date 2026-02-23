package com.example.controller;

import com.example.model.Band;
import com.example.model.Musician;
import com.example.repository.MusicianRepository;
import com.example.service.BandService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bands")
public class BandController {

    private final BandService bandService;
    private final MusicianRepository musicianRepository;

    public BandController(BandService bandService, MusicianRepository musicianRepository) {
        this.bandService = bandService;
        this.musicianRepository = musicianRepository;
    }

    // Create Band
    @PostMapping
    public Band createBand(@RequestBody Band band) {
        return bandService.saveBand(band);
    }

    // Get all bands
    @GetMapping
    public List<Band> getAllBands() {
        return bandService.getAllBands();
    }

    // Add musician to band
    @PostMapping("/{bandId}/musicians")
    public Musician addMusician(@PathVariable Integer bandId, @RequestBody Musician musician) {
        Band band = bandService.getBandById(bandId);
        musician.setBand(band);
        return musicianRepository.save(musician);
    }

    // Delete band
    @DeleteMapping("/{id}")
    public String deleteBand(@PathVariable Integer id) {
        bandService.deleteBand(id);
        return "Band deleted successfully";
    }
}
