package com.RBV.demo;


public class Product {
    private String prodName;
    private int prodId;
    private int price;

    public Product(int prodId, String prodName, int price){
        this.prodId = prodId;
        this.prodName = prodName;
        this.price = price;
    }   

    public String getProdName() {
        return prodName;
    }

    public int getProdId() {
        return prodId;
    }

    public int getPrice() {
        return price;
    }

    public void setProdId(int prodId) {
        this.prodId = prodId;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Product{");
        sb.append("prodName=").append(prodName);
        sb.append(", prodId=").append(prodId);
        sb.append(", price=").append(price);
        sb.append('}');
        return sb.toString();
    }
}