package com.multicategory.backend.wishlist;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository
        extends JpaRepository<Wishlist, Integer> {

    List<Wishlist> findByUserId(Integer userId);

    Wishlist findByUserIdAndProductId(
            Integer userId,
            Integer productId
    );

    void deleteByUserIdAndProductId(
            Integer userId,
            Integer productId
    );
}