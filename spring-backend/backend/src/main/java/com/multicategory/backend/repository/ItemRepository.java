package com.multicategory.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.multicategory.backend.models.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

}
