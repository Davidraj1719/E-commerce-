package com.example.DressShop.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DressItem {
	
	
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String decription;
	private String fabric;
	private String size;
	private Double price;
	private Double discount;
	private String imageurl;
	public DressItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DressItem(String name, String decription, String fabric, String size, Double price, Double discount,
			String imageurl) {
		super();
		this.name = name;
		this.decription = decription;
		this.fabric = fabric;
		this.size = size;
		this.price = price;
		this.discount = discount;
		this.imageurl = imageurl;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDecription() {
		return decription;
	}
	public void setDecription(String decription) {
		this.decription = decription;
	}
	public String getFabric() {
		return fabric;
	}
	public void setFabric(String fabric) {
		this.fabric = fabric;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Double getDiscount() {
		return discount;
	}
	public void setDiscount(Double discount) {
		this.discount = discount;
	}
	public String getImageurl() {
		return imageurl;
	}
	public void setImageurl(String imageurl) {
		this.imageurl = imageurl;
	}
	public DressItem save(DressItem dI) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	

}
