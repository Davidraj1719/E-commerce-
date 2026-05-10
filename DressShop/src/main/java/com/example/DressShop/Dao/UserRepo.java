package com.example.DressShop.Dao;

import com.example.DressShop.Model.*;

import java.util.Optional;

import org.springframework.data.repository.Repository;

public interface UserRepo extends Repository<User,Integer> {
	Optional<User>findByemail(Long id);

	User save(User user);


 
}
