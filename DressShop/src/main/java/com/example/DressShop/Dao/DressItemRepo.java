package com.example.DressShop.Dao;
import com.example.DressShop.Model.*;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DressItemRepo extends JpaRepository<DressItem,Integer>{

	Optional<DressItem> findById(Long id);

	void deleteById(Long id);

}
