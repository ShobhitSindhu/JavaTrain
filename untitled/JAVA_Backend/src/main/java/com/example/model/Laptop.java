package com.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;  // Changed from int to Integer

    private String brand;
    private String model;
    private double price;
    @GetMapping("/list")
    public List<Laptop> list()
    {
        return lr.findAll();
    }
    @GetMapping("/findOne/{index}")
    public Optional<Laptop> findOne(@PathVariable int index)
    {
        return lr.findById(index);
    }
    @PutMapping("/update/{index}")
    public Laptop update(@PathVariable int index,@RequestBody Laptop newLaptop)
    {
        Optional<Laptop> oldLaptop=lr.findById(index);
        oldLaptop.get().setBrand(newLaptop.getBrand());
        oldLaptop.get().setRAM(newLaptop.getRAM());
        oldLaptop.get().setPrice(newLaptop.getPrice());
        lr.save(oldLaptop.get());
        return oldLaptop.get();
    }
    @DeleteMapping("/delete/{index}")
    public void delete(@PathVariable int index)
    {
        lr.deleteById(index);
    }
}
