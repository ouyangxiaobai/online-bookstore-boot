package com.wfuhui.modules.book.service;

import com.wfuhui.modules.book.entity.HistoryEntity;

import java.util.List;
import java.util.Map;

/**
 * 阅读历史
 * 
 * @author lizhengle
 * @email 
 */
public interface HistoryService {
	
	HistoryEntity queryObject(Integer id);
	
	List<HistoryEntity> queryList(Map<String, Object> map);
	
	int queryTotal(Map<String, Object> map);
	
	void save(HistoryEntity history);
	
	void update(HistoryEntity history);
	
	void delete(Integer id);
	
	void deleteBatch(Integer[] ids);

	List<Map<String, String>> queryHistoryCount();
}
