package com.wfuhui.modules.book.dao;

import org.apache.ibatis.annotations.Mapper;

import com.wfuhui.modules.book.entity.BookPicEntity;
import com.wfuhui.modules.sys.dao.BaseDao;

/**
 * 小说图片
 * 
 * @author lzl
 * @email 
 * @date 2017-07-14 13:43:12
 */
@Mapper
public interface BookPicDao extends BaseDao<BookPicEntity> {

	String[] queryByBookId(Integer bookId);

	void deleteByBookId(Integer bookId);
	
}
