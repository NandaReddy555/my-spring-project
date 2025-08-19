package com.springbootrest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class OrderWrapper {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	 private int id;
	 private int totalprice;
	 private int qty;
	 private String ststus;
	 private String pname;
	 
    public OrderWrapper() {}

	public OrderWrapper(int id, int totalprice, int qty, String ststus, String pname) {
		super();
		this.id = id;
		this.totalprice = totalprice;
		this.qty = qty;
		this.ststus = ststus;
		this.pname = pname;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getTotalprice() {
		return totalprice;
	}

	public void setTotalprice(int totalprice) {
		this.totalprice = totalprice;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public String getStstus() {
		return ststus;
	}

	public void setStstus(String ststus) {
		this.ststus = ststus;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}
    
}
