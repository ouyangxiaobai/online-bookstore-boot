package com.wfuhui.modules.book.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wfuhui.modules.book.entity.ChapterEntity;
import com.wfuhui.modules.book.service.ChapterService;
import com.wfuhui.common.utils.Query;
import com.wfuhui.common.utils.R;




/**
 * 章节
 * 
 * @author lizhengle
 * @email 
 */
@RestController
@RequestMapping("chapter")
public class ChapterController {
	@Autowired
	private ChapterService chapterService;
	
	/**
	 * 列表
	 */
	@RequestMapping("/list")
	public R list(@RequestParam Map<String, Object> params){
		//查询列表数据
        Query query = new Query(params);

		List<ChapterEntity> chapterList = chapterService.queryList(query);
		int total = chapterService.queryTotal(query);
		
		return R.ok().put("rows", chapterList).put("total", total);
	}
	
	
	/**
	 * 信息
	 */
	@RequestMapping("/info/{id}")
	public R info(@PathVariable("id") Integer id){
		ChapterEntity chapter = chapterService.queryObject(id);
		
		return R.ok().put("chapter", chapter);
	}
	
	/**
	 * 保存
	 */
	@RequestMapping("/save")
	public R save(@RequestBody ChapterEntity chapter){
		chapter.setCreateTime(new Date());
		chapterService.save(chapter);
		
		return R.ok();
	}
	
	/**
	 * 修改
	 */
	@RequestMapping("/update")
	public R update(@RequestBody ChapterEntity chapter){
		chapterService.update(chapter);
		
		return R.ok();
	}
	
	/**
	 * 删除
	 */
	@RequestMapping("/delete")
	public R delete(@RequestBody Integer[] ids){
		chapterService.deleteBatch(ids);
		
		return R.ok();
	}
	
}
