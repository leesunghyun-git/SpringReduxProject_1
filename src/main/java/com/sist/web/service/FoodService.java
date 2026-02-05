package com.sist.web.service;

import java.util.List;


import com.sist.web.entity.FoodEntity;
import com.sist.web.vo.FoodDTO;

public interface FoodService {
	List<FoodDTO> foodListData(int start);	
	int foodTotalPage(); // count
	FoodEntity findByFno(int fno);
}
