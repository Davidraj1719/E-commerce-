package com.example.DressShop.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DressShop.Dao.*;
import com.example.DressShop.Model.*;
import java.util.*;

@RestController
@RequestMapping("/admin/dress")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private DressItemRepo repo;

    // ✅ Add Dress
    @PostMapping("/add")
    public DressItem addDress(@RequestBody DressItem dress) {
        return repo.save(dress);
    }

    // ✅ Get All Dresses
    @GetMapping("/all")
    public List<DressItem> getAll() {
        return repo.findAll();
    }

    // ✅ Get Dress by ID
    @GetMapping("/single/{id}")
    public DressItem getById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // ✅ Update Dress
    @PutMapping("/update/{id}")
    public DressItem update(@PathVariable Long id, @RequestBody DressItem newDress) {

        DressItem old = repo.findById(id).orElse(null);

        if (old != null) {
            old.setName(newDress.getName());
            old.setDecription(newDress.getDecription());
            old.setFabric(newDress.getFabric());
            old.setSize(newDress.getSize());
            old.setPrice(newDress.getPrice());
            old.setDiscount(newDress.getDiscount());
            old.setImageurl(newDress.getImageurl());

            return repo.save(old);
        }

        return null;
    }

    // ✅ Delete Dress
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}