package com.wfuhui.modules.book.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wfuhui.modules.book.dao.EvaluationDao;
import com.wfuhui.modules.book.entity.EvaluationEntity;
import com.wfuhui.modules.book.service.EvaluationService;


@Service("evaluationService")
public class EvaluationServiceImpl implements EvaluationService {
	@Autowired
	private EvaluationDao evaluationDao;
	
	@Override
	public EvaluationEntity queryObject(Integer id){
		return evaluationDao.queryObject(id);
	}
	
	@Override
	public List<EvaluationEntity> queryList(Map<String, Object> map){
		return evaluationDao.queryList(map);
	}
	
	@Override
	public int queryTotal(Map<String, Object> map){
		return evaluationDao.queryTotal(map);
	}
	
	@Override
	public void save(EvaluationEntity evaluation){
			evaluationDao.save(evaluation);
	}
	
	@Override
	public void update(EvaluationEntity evaluation){
		evaluationDao.update(evaluation);
	}
	
	@Override
	public void delete(Integer id){
		evaluationDao.delete(id);
	}
	
	@Override
	public void deleteBatch(Integer[] ids){
		evaluationDao.deleteBatch(ids);
	}
	
}
