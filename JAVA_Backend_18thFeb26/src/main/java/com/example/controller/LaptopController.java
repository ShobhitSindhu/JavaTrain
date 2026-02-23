package com.example.controller;

import com.example.model.Laptop;
import com.example.service.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laptop")
public class LaptopController {

    @Autowired
    private LaptopService service;

    @PostMapping("/add")
    public Laptop add(@RequestBody Laptop laptop){
        return service.addLaptop(laptop);
    }

    @GetMapping("/list")
    public List<Laptop> list(){
        return service.getAll();
    }

    @GetMapping("/findOne/{id}")
    public Laptop findOne(@PathVariable int id){
        return service.getById(id);
    }

    @PutMapping("/update/{id}")
    public Laptop update(@PathVariable int id, @RequestBody Laptop laptop){
        return service.updateLaptop(id, laptop);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.deleteLaptop(id);
        return "Deleted successfully";
    }

    @GetMapping("/findByBrand/{brand}")
    public List<Laptop> findByBrand(@PathVariable String brand){
        return service.getByBrand(brand);
    }
}
