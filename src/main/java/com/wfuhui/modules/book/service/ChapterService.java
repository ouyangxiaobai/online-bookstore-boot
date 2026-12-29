package com.wfuhui.modules.book.service;

import com.wfuhui.modules.book.entity.ChapterEntity;

import java.util.List;
import java.util.Map;

/**
 * 章节
 * 
 * @author lizhengle
 * @email 
 */
public interface ChapterService {
	
	ChapterEntity queryObject(Integer id);
	
	List<ChapterEntity> queryList(Map<String, Object> map);
	
	int queryTotal(Map<String, Object> map);
	
	void save(ChapterEntity chapter);
	
	void update(ChapterEntity chapter);
	
	void delete(Integer id);
	
	void deleteBatch(Integer[] ids);
}
