package com.example.service;

import com.example.model.Band;
import com.example.repository.BandRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BandService {

    private final BandRepository bandRepository;

    public BandService(BandRepository bandRepository) {
        this.bandRepository = bandRepository;
    }

    public Band saveBand(Band band) {
        return bandRepository.save(band);
    }

    public List<Band> getAllBands() {
        return bandRepository.findAll();
    }

    public Band getBandById(Integer id) {
        return bandRepository.findById(id).orElse(null);
    }

    public void deleteBand(Integer id) {
        bandRepository.deleteById(id);
    }
}
