package com.multicategory.backend.wishlist;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.multicategory.backend.models.Item;
import com.multicategory.backend.repository.ItemRepository;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private ItemRepository itemRepository;

    public Wishlist add(
            Integer userId,
            Integer productId
    ){

        Wishlist existing =
                wishlistRepository.findByUserIdAndProductId(
                        userId,
                        productId
                );

        if(existing != null){
            return existing;
        }

        Wishlist item =
                new Wishlist(userId, productId);

        return wishlistRepository.save(item);
    }

    public List<Item> getUserWishlist(Integer userId){

        List<Wishlist> wishlist =
                wishlistRepository.findByUserId(userId);

        List<Item> products =
                new ArrayList<>();

        for(Wishlist w : wishlist){

            Item product =
                    itemRepository.findById(
                            Long.valueOf(w.getProductId())
                    ).orElse(null);

            if(product != null){
                products.add(product);
            }
        }

        return products;
    }

    public void remove(
            Integer userId,
            Integer productId
    ){
        wishlistRepository.deleteByUserIdAndProductId(
                userId,
                productId
        );
    }
}