package com.multicategory.backend.controller;

import java.util.Map;
import com.multicategory.backend.models.Item;
import com.multicategory.backend.models.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.multicategory.backend.service.UsersService;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "http://localhost:5173")
public class UsersController {

    @Autowired
    UsersService usersService;

    @PostMapping("user/signin")
    public Object signin(@RequestBody Map<String, Object> data) {
        return usersService.signin(data);
    }

    @PostMapping("user/signup")
    public Object signup(@RequestBody Users user) {
        return usersService.signup(user);
    }

    @GetMapping("admin/users")
    public Object getAllUsers() {
        return usersService.getAllUsers();
    }

    @GetMapping("admin/products")
    public Object getAllProducts() {
        return usersService.getAllProducts();
    }

    @PostMapping("admin/products")
    public Object addProduct(@RequestBody Item item) {
        return usersService.addProduct(item);
        
    }
    @GetMapping("products")
    public Object getProducts() {
        return usersService.getAllProducts();
    }

    @DeleteMapping("admin/products/{id}")
    public Object deleteProduct(@PathVariable Long id) {
        usersService.deleteProduct(id);
        return "Product deleted";
    }

    @PutMapping("admin/products/{id}")
    public Object updateProduct(
            @PathVariable Long id,
            @RequestBody Item item) {
        return usersService.updateProduct(id, item);
    }
}