package com.sist.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sist.web.entity.RecipeDetailEntity;

@Repository
public interface RecipeDetailRepository extends JpaRepository<RecipeDetailEntity, Integer>{
	RecipeDetailEntity findByNo(@Param("no")int no);
}
