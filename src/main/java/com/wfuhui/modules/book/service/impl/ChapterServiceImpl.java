package com.wfuhui.modules.book.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

import com.wfuhui.modules.book.dao.ChapterDao;
import com.wfuhui.modules.book.entity.ChapterEntity;
import com.wfuhui.modules.book.service.ChapterService;



@Service("chapterService")
public class ChapterServiceImpl implements ChapterService {
	@Autowired
	private ChapterDao chapterDao;
	
	@Override
	public ChapterEntity queryObject(Integer id){
		return chapterDao.queryObject(id);
	}
	
	@Override
	public List<ChapterEntity> queryList(Map<String, Object> map){
		return chapterDao.queryList(map);
	}
	
	@Override
	public int queryTotal(Map<String, Object> map){
		return chapterDao.queryTotal(map);
	}
	
	@Override
	public void save(ChapterEntity chapter){
		chapterDao.save(chapter);
	}
	
	@Override
	public void update(ChapterEntity chapter){
		chapterDao.update(chapter);
	}
	
	@Override
	public void delete(Integer id){
		chapterDao.delete(id);
	}
	
	@Override
	public void deleteBatch(Integer[] ids){
		chapterDao.deleteBatch(ids);
	}
	
}
