package com.restaurant.bai3.service;

import com.restaurant.common.Dish;

import java.util.List;

public interface AdminDishService {
    List<Dish> getAllDishes();
    Dish findById(Long id);
}