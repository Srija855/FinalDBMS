package com.multicategory.backend.wishlistmongo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface WishlistMongoRepository
        extends MongoRepository<WishlistDocument, String> {

    List<WishlistDocument> findByUserId(
            Integer userId
    );

    void deleteByUserIdAndProductId(
            Integer userId,
            Integer productId
    );
}