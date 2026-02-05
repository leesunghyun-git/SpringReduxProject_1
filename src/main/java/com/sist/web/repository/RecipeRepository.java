package com.sist.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sist.web.entity.RecipeEntity;
@Repository
public interface RecipeRepository extends JpaRepository<RecipeEntity, Integer>{

}
