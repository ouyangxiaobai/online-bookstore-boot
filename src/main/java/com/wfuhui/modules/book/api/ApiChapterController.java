package com.wfuhui.modules.book.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wfuhui.common.annotation.AuthIgnore;
import com.wfuhui.common.utils.Query;
import com.wfuhui.common.utils.R;
import com.wfuhui.modules.book.entity.ChapterEntity;
import com.wfuhui.modules.book.service.ChapterService;

/**
 * 章节接口
 * @author lzl
 * qq:2803180149
 */
@RestController
@RequestMapping("/api/chapter")
public class ApiChapterController {
	
	@Autowired
	private ChapterService chapterService;
	
	/**
	 * 查询列表
	 * @param map
	 * @return
	 */
	@AuthIgnore
	@GetMapping("list")
    public R list(@RequestParam Map<String, Object> map){
		Query query = new Query(map);
    	List<ChapterEntity> chapterList = chapterService.queryList(query);
    	Integer total = chapterService.queryTotal(map);
        return R.ok().put("chapterList", chapterList).put("total", total);
    }
	
	@AuthIgnore
	@GetMapping("listAll")
    public R listAll(@RequestParam Map<String, Object> map){
    	List<ChapterEntity> chapterList = chapterService.queryList(map);
        return R.ok().put("chapterList", chapterList);
    }
    
	/**
	 * 详情
	 * @param id
	 * @return
	 */
	@AuthIgnore
    @GetMapping("detail")
    public R detail(int id){
    	ChapterEntity chapter = chapterService.queryObject(id);
    	return R.ok().put("chapter", chapter);
    }
    
}
