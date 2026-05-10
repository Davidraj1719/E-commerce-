package com.example.DressShop.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

import com.example.DressShop.Dao.*;
import com.example.DressShop.Model.*;

public class DressItemService {
	
	@Autowired
	DressItemRepo product;
	public void set(DressItem dress) {
		product.save(dress);
	}
	public List<DressItem> set1(){
		return product.findAll();	
	}
	
	public void set2(int id) {
		product.deleteById(id);
	}
	public Optional<DressItem> set3(int id){
		return product.findById(id);
	}

}
