package com.sist.web.service;
import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.sist.web.entity.*;
import com.sist.web.repository.*;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService{
	private final RecipeDetailRepository rdRepo;
	private final RecipeRepository rRepo;
	@Override
	public Page<RecipeEntity> findAll(Pageable pageable) {
		// TODO Auto-generated method stub
		return rRepo.findAll(pageable);
	}
	@Override
	public int recipeTotalPage() {
		// TODO Auto-generated method stub
		return (int)(Math.ceil(rRepo.count()/12.0));
	}
	@Override
	public RecipeDetailEntity findByNo(int no) {
		// TODO Auto-generated method stub
		return rdRepo.findByNo(no);
	}
}
