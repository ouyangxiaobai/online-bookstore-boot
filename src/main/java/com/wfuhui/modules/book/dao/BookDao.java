package com.wfuhui.modules.book.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.wfuhui.modules.book.entity.BookEntity;
import com.wfuhui.modules.sys.dao.BaseDao;

/**
 * 小说
 * 
 * @author lzl
 * @email 
 * @date 2017-07-14 13:43:12
 */
@Mapper
public interface BookDao extends BaseDao<BookEntity> {

	void updateStatus(@Param("status")Integer status, @Param("ids")Integer[] ids);
	
	void delStock(@Param("id")Integer id, @Param("stock")int stock);

	void addStock(@Param("id")Integer id, @Param("stock")int stock);

	List<BookEntity> queryListHistory();
	List<BookEntity> getGoodsByhit();

	List<BookEntity> queryListEvaluate();

	List<Long> getAllUserIDlist();
	List<Long> getTopicIDlistByUserID(Long userId);
	List<Long> findIDOrderByDate();

	List<BookEntity> findByTopicidIn(List<Long> list);
}
