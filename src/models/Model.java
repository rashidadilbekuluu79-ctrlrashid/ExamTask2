package models;

import enums.Category;

import java.time.LocalDate;

public class Model {
    private int id;
    private String name;
    private int article;
    private String CPU;
    private double price;
    private double discount;
    private LocalDate createdDate;
    private Category category;

    public Model() {
    }

    public Model(int id, String name, int article, String CPU, double price, double discount, LocalDate createdDate, Category category) {
        this.id = id;
        this.name = name;
        this.article = article;
        this.CPU = CPU;
        this.price = price;
        this.discount = discount;
        this.createdDate = createdDate;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getArticle() {
        return article;
    }

    public void setArticle(int article) {
        this.article = article;
    }

    public String getCPU() {
        return CPU;
    }

    public void setCPU(String CPU) {
        this.CPU = CPU;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "\nModel" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", article=" + article +
                ", CPU='" + CPU + '\'' +
                ", price=" + price +
                ", discount=" + discount +
                ", createdDate=" + createdDate +
                ", category=" + category +
                '}';
    }
}
