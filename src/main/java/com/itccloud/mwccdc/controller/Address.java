package com.itccloud.mwccdc.controller;

public class Address {
	
	public Address(String address) {
		super();
		this.address = address;
	}
	
	private String address;
	
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	@Override
	public String toString() {
		return "Address [address=" + address +"]";
	}
	

}
