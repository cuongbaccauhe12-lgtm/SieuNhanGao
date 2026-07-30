package com.example.demo3.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(
        name = "category"
)
public class Category {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @Column(
            nullable = false,
            length = 100
    )
    private @NotBlank(
            message = "Tên danh mục không được để trống!"
    ) @Size(
            min = 2,
            max = 100,
            message = "Tên danh mục phải có từ 2 đến 100 ký tự!"
    ) String name;
    @Column(
            length = 255
    )
    private @NotBlank(
            message = "Mô tả không được để trống!"
    ) @Size(
            max = 255,
            message = "Mô tả tối đa 255 ký tự!"
    ) String description;

    public Category() {
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
