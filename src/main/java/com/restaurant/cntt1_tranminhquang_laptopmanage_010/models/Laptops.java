package com.restaurant.cntt1_tranminhquang_laptopmanage_010.models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

public class Laptops {
    private Long id;
    @NotBlank(message = "Tên Không Được Để Trống")
    private String name;
    @NotBlank(message = "Nhẫn hàng không được để trống")
    private String braand;
    @Min(value = 1000000 ,message = "Giá tối thiểu phải lớn hơn 1.000.000")
    private Double price;
    @Min(value = 0 , message = "Số lượng phải lớn hơn 0")
    private int quantity;
    private String img;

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

    public String getBraand() {
        return braand;
    }

    public void setBraand(String braand) {
        this.braand = braand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Laptops() {
    }

    public Laptops(Long id, String name, String braand, Double price, int quantity, String img) {
        this.id = id;
        this.name = name;
        this.braand = braand;
        this.price = price;
        this.quantity = quantity;
        this.img = img;
    }

    
}
