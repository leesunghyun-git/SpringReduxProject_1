package com.sist.web.service;
import java.util.*;

import org.springframework.stereotype.Service;

import com.sist.web.entity.*;
import com.sist.web.repository.FoodRepository;
import com.sist.web.vo.FoodDTO;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class FoodServiceImpl implements FoodService{
	private final FoodRepository fRepo;
	@Override
	public FoodEntity findByFno(int fno) {
		// TODO Auto-generated method stub
		return fRepo.findByFno(fno);
	}
	@Override
	public List<FoodDTO> foodListData(int start) {
		// TODO Auto-generated method stub
		return fRepo.foodListData(start);
	}
	@Override
	public int foodTotalPage() {
		// TODO Auto-generated method stub
		return (int)(Math.ceil(fRepo.count()/12.0));
	}
}
