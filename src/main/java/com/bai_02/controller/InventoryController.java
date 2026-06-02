package com.bai_02.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @GetMapping
    public String getProducts() {
        return "Danh sách sản phẩm";
    }

    @PostMapping
    public String addProduct() {
        return "Thêm sản phẩm thành công";
    }

    @PutMapping("/{id}")
    public String updateProduct(
            @PathVariable Long id) {

        return "Cập nhật sản phẩm " + id;
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id) {

        return "Xóa sản phẩm " + id;
    }
}