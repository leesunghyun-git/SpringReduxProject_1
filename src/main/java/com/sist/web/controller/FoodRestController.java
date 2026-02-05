package com.sist.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.sist.web.service.FoodService;

import lombok.RequiredArgsConstructor;
import java.util.*;
import com.sist.web.vo.*;
import com.sist.web.entity.*;

@RestController // 자동으로 JSON변경 => Jackson
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FoodRestController {
	private final FoodService fService;
	
	@GetMapping("/food/list_react/{page}")
	public ResponseEntity<Map> food_list_react(@PathVariable("page")int page){
		// /food/list_react/1
		Map map = new HashMap();
		
		try {
			List<FoodDTO> list = fService.foodListData((page-1)*12);
			int totalPage = fService.foodTotalPage();
			int startPage = ((page-1)/10*10)+1;
			int endPage = ((page-1)/10*10)+10;
			if(endPage>totalPage)
				endPage=totalPage;
			map.put("list", list);
			map.put("totalPage", totalPage);
			map.put("startPage", startPage);
			map.put("endPage", endPage);
		}catch(Exception ex) {
			ex.printStackTrace();
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<>(map,HttpStatus.OK);
	}
	
	@GetMapping("/food/detail_react/{fno}")
	public ResponseEntity<FoodEntity> food_detail_react(@PathVariable("fno")int fno)
	{
		FoodEntity entity = null;
		try {
			entity= fService.findByFno(fno);
		}catch(Exception ex) {
			ex.printStackTrace();
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<FoodEntity>(entity,HttpStatus.OK);
	}
}
