package com.example.DressShop.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DressShop.Dao.DressItemRepo;
import com.example.DressShop.Model.DressItem;

import java.util.*;
@RestController
@RequestMapping("/customer/dress")
@CrossOrigin("*")
public class CustomerController {

    @Autowired
    private DressItemRepo repo;

    @GetMapping("/all")
    public List<DressItem> getAllDresses() {
        return repo.findAll();
    }

    @GetMapping("/single/{id}")
    public DressItem getDressById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
    
    @GetMapping("/search/{id}")
    public DressItem getSearchById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Dress not found with id: " + id));
    }
}
