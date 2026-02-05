package com.sist.web.repository;
import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sist.web.entity.*;
import com.sist.web.vo.*;
@Repository
public interface FoodRepository extends JpaRepository<FoodEntity, Integer>{
	/*
	 * 	*** 1. 일반 SQL ==> Native Query
	 *  2. JPQL => 객체(Entity)를 이용하는 방식
	 *  	1. Java Persistence Query Language
	 *  	2. JPQL => SQL문장이 아니다
	 *  			=> 테이블 조회하는 언어가 아니다 => Entity 객체를 이용한 조회 방식
	 *  			=> Emp
	 *  			   SELECT e
	 *  			   FROM Emp e
	 *  				    ---- 테이블 X => 객체명 ==> 반드시 별칭을 이용한다
	 *  			   SELECT e
	 *  			   FROM Emp e
	 *  			   WHERE e.empno = 7788
	 *  
	 *  			   SELECT e
	 *  			   FROM Emp e
	 *  			   WHERE e.empno = :empno (@Param("empno")int empno)
	 *  			  => WHERE e.empno=?1
	 *  
	 *  	=> SELECT e,d
	 *  	   FROM Emp e
	 *  	   JOIN Dept d
	 *  	   ON e.deptno = d.deptno
	 *  
	 *  	=> 집계함수
	 *  	   SELECT COUNT(e)
	 *  	   FROM Emp e
	 *  	   => SUM / AVG / MAX / MIN
	 *      => ORDER BY
	 *         SELECT e
	 *         FROM Emp e
	 *         ORDER BY e.empno ASC e.sal DESC
	 *      => record
	 *      => SELECT new com.sist.web.vo.FoodVO(
	 *      	f.fno,
	 *          f.name,
	 *          f.poster
	 *         )
	 *         FROM FoodEntity f
	 *  
	 *  *** 3. 메소드 규칙
	 *      => 메소드명 = Query => 자동으로 SQL생성 : Spring AI => SQL을 자동 생성
	 *      => [리턴형] findBy[조건][연산자][정렬]
	 *         예) findByname(String name)
	 *         findByNameContaining(String name)
	 *         		     ----------
	 *         WHERE name LIKE '%값%'
	 *         findByNameStartWith(String name)
	 *         WHERE name LIKE '값%'
	 *      => findBy
	 *         getBy
	 *         readBy
	 *         queryBy
	 *         ------------- 조회 (SELECT) => WHERE
	 *         existsBy : 존재여부 ==> SubQuery
	 *         countBy : 몇개
	 *         
	 *      => WHERE 조건
	 *         = =====> Is,Equals ==> 생략 findByName
	 *         !=       Not       ==> findByNameNot
	 *         >        GreaterThan=> findByHitGreaterThan(int hit)
	 *         <        LessThan   => findByHitLessThan(int hit)
	 *         BETWEEN  Between   ==> findBySalBetween(int a,int b)
	 *         IN       In        
	 *         LIKE     => Containing
	 *         			=> StartWith / EndsWith
	 *         NULL     => findByPosterIsNull()
	 *           		=> findByPosterIsNotNull()
	 *         OR / AND
	 *         findByEmpnoAndSal(int empno,int sal)
	 *         findByEmpnoOrSal(int empno,int sal)
	 *  		
	 *    	   ORDER BY
	 *    	   findBySalOrderBySalDESC()
	 *         findBySalOrderBySalASC()
	 *         
	 *         DISTINCT
	 *         findDistinctByDeptno
	 *         
	 *         deleteByEmpno(int empno)
	 *         ------------------------------ 7:3 => myBatis / jpa
	 *         
	 *         JOIN => 설정
	 *         
	 *         -------------------------------------
	 *         
	 *         1. Spring-Boot / SpringFramework / NodeJs
	 *         2. Oracle / MySQL / MariaDB
	 *         3. VueJS / ReactJS / TypeScript
	 *              | 		|
	 *            NustJS   NextJS
	 *            Pinia	   TanstackQuery
	 *         4. AWS / Docker => DevOps
	 */
	@Query(value="""
			SELECT fno,poster,name FROM menupan_food ORDER BY fno ASC OFFSET :start ROWS FETCH NEXT 12 ROWS ONLY
			""",nativeQuery = true)
	List<FoodDTO> foodListData(@Param("start")int start);
	
	// 상세보기
	FoodEntity findByFno(int fno);
}
