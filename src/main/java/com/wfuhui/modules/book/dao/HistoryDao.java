package com.wfuhui.modules.book.dao;

import com.wfuhui.modules.book.entity.HistoryEntity;
import com.wfuhui.modules.sys.dao.BaseDao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 阅读历史
 * 
 * @author lizhengle
 * @email 
 */
@Mapper
public interface HistoryDao extends BaseDao<HistoryEntity> {

	HistoryEntity query(@Param("bookId")Integer bookId, @Param("memberId")Integer memberId);

	List<Map<String, String>> queryHistoryCount();
	
}
