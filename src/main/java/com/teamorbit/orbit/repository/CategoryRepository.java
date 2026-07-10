package com.teamorbit.orbit.repository;

import com.teamorbit.orbit.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
