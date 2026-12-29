package com.wfuhui.modules.book.service;

import java.util.List;
import java.util.Map;

import com.wfuhui.modules.book.entity.EvaluationEntity;

/**
 * 订单评价
 * 
 * @author lizhengle
 * @email 
 */
public interface EvaluationService {
	
	EvaluationEntity queryObject(Integer id);
	
	List<EvaluationEntity> queryList(Map<String, Object> map);
	
	int queryTotal(Map<String, Object> map);
	
	void save(EvaluationEntity evaluation);
	
	void update(EvaluationEntity evaluation);
	
	void delete(Integer id);
	
	void deleteBatch(Integer[] ids);
}
