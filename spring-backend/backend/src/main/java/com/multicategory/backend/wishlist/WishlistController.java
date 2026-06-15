package com.multicategory.backend.wishlist;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.multicategory.backend.models.Item;

@RestController
@RequestMapping("/wishlist")
@CrossOrigin("*")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/add")
    public Wishlist addWishlist(
            @RequestParam Integer userId,
            @RequestParam Integer productId
    ){
        return wishlistService.add(
                userId,
                productId
        );
    }

    @GetMapping("/{userId}")
    public List<Item> getWishlist(
            @PathVariable Integer userId
    ){
        return wishlistService.getUserWishlist(
                userId
        );
    }

    @DeleteMapping("/remove")
    public void removeWishlist(
            @RequestParam Integer userId,
            @RequestParam Integer productId
    ){
        wishlistService.remove(
                userId,
                productId
        );
    }
}