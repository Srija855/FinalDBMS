package com.multicategory.backend.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.multicategory.backend.models.Item;
import com.multicategory.backend.models.Users;
import com.multicategory.backend.repository.ItemRepository;
import com.multicategory.backend.repository.UsersRepository;
import com.multicategory.backend.security.JwtUtil;

@Service
public class UsersService {

    @Autowired
    UsersRepository usersRepository;

    @Autowired
    ItemRepository itemRepository;

    @Autowired
    JwtUtil jwtUtil;

    public Object signup(Users user) {

        Map<String, Object> response = new HashMap<>();

        try {

            Users existing =
                    usersRepository.findByEmail(
                            user.getEmail()
                    );

            if (existing != null) {
                response.put("code", 409);
                response.put("message", "Email already exists");
                return response;
            }

            user.setRole(1);
            user.setStatus(1);

            usersRepository.save(user);

            response.put("code", 200);
            response.put(
                    "message",
                    "Account created successfully"
            );

        } catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());
        }

        return response;
    }

    public Object signin(
            Map<String, Object> data
    ) {

        Map<String, Object> response =
                new HashMap<>();

        try {

            String email =
                    data.get("email").toString();

            String password =
                    data.get("password").toString();

            Users user =
                    usersRepository.findByEmail(
                            email
                    );

            if (
                    user != null &&
                    user.getPassword().equals(password)
            ) {

                String token =
                        jwtUtil.generateToken(
                                user.getEmail(),
                                user.getRole()
                        );

                response.put("code", 200);
                response.put(
                        "message",
                        "Login success"
                );
                response.put(
                        "role",
                        user.getRole()
                );
                response.put(
                        "token",
                        token
                );
                response.put(
                        "user",
                        user
                );

            } else {

                response.put("code", 401);
                response.put(
                        "message",
                        "Invalid credentials"
                );
            }

        } catch (Exception e) {

            response.put("code", 500);
            response.put(
                    "message",
                    e.getMessage()
            );
        }

        return response;
    }

    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    public List<Item> getAllProducts() {
        return itemRepository.findAll();
    }

    public Item addProduct(Item item) {
        return itemRepository.save(item);
    }

    public void deleteProduct(Long id) {
        itemRepository.deleteById(id);
    }

    public Item updateProduct(
            Long id,
            Item updatedItem
    ) {

        Item item =
                itemRepository.findById(id)
                        .orElse(null);

        if (item != null) {

            item.setItemName(
                    updatedItem.getItemName()
            );

            item.setDescription(
                    updatedItem.getDescription()
            );

            item.setPrice(
                    updatedItem.getPrice()
            );

            item.setImageUrl(
                    updatedItem.getImageUrl()
            );

            item.setCategoryId(
                    updatedItem.getCategoryId()
            );

            return itemRepository.save(item);
        }

        return null;
    }
}