package com.wfuhui.modules.book.service;

import java.util.List;
import java.util.Map;

import com.wfuhui.modules.book.entity.BookEntity;

/**
 * 小说
 * 
 * @author lzl
 * @email 
 */
public interface BookService {
	
	BookEntity queryObject(Integer id);
	
	List<BookEntity> queryList(Map<String, Object> map);
	
	int queryTotal(Map<String, Object> map);
	
	void save(BookEntity book);
	
	void update(BookEntity book);
	
	void delete(Integer id);
	
	void deleteBatch(Integer[] ids);
	
	void updateStatus(Integer status, Integer[] ids);

	List<BookEntity> queryListHistory();

	List<BookEntity> queryListEvaluate();
}
