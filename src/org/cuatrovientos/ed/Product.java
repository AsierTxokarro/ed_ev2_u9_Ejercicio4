package org.cuatrovientos.ed;

public class Product {
private String name;
private int qty;
private float price;
public Product() {
	this.name = "";
	this.qty = 0;
	this.price = 0f;
}
public Product(String name, int qty, float price) {
	this.name = name;
	this.qty = qty;
	this.price = price;
}
@Override
public String toString() {
	return "Product [name=" + this.name + ", qty=" + this.qty + ", price=" + this.price + "]";
}
public float total(){
	return this.qty * this.price;
}
public String getName() {
	// TODO Auto-generated method stub
	return name;
}
public int getCantidad() {
	// TODO Auto-generated method stub
	return qty;
}
public float getPrecio() {
	// TODO Auto-generated method stub
	return price;
}
}
