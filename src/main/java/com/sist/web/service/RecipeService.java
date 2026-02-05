package com.sist.web.service;
import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.sist.web.entity.*;
public interface RecipeService {
	Page<RecipeEntity> findAll(Pageable pageable);
	int recipeTotalPage();
	RecipeDetailEntity findByNo(int no);
}
