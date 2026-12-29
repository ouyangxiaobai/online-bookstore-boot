package com.wfuhui.modules.book.dao;

import com.wfuhui.modules.book.entity.ChapterEntity;
import com.wfuhui.modules.sys.dao.BaseDao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

/**
 * 章节
 * 
 * @author lizhengle
 * @email 
 */
@Mapper
public interface ChapterDao extends BaseDao<ChapterEntity> {

	List<ChapterEntity> queryByBookId(Integer id);
	
}
