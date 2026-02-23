package com.example.service;

import com.example.exception.ResourceNotFoundException;
import com.example.model.Laptop;
import com.example.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaptopService {

    @Autowired
    private LaptopRepository repository;

    public Laptop addLaptop(Laptop laptop){
        return repository.save(laptop);
    }

    public List<Laptop> getAll(){
        return repository.findAll();
    }

    public Laptop getById(int id){
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));
    }

    public Laptop updateLaptop(int id, Laptop newLaptop){

        Laptop laptop = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));

        laptop.setBrand(newLaptop.getBrand());
        laptop.setPrice(newLaptop.getPrice());
        laptop.setRam(newLaptop.getRam());

        return repository.save(laptop);
    }

    public void deleteLaptop(int id){

        Laptop laptop = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Laptop not found with id: " + id));

        repository.delete(laptop);
    }

    public List<Laptop> getByBrand(String brand){
        return repository.findByBrand(brand);
    }
}
