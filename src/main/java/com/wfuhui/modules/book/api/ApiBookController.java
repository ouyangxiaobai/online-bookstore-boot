package com.wfuhui.modules.book.api;

import java.util.List;
import java.util.Map;

import com.alibaba.fastjson.JSON;
import com.wfuhui.modules.sys.entity.SysUserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.wfuhui.common.annotation.AuthIgnore;
import com.wfuhui.common.utils.Query;
import com.wfuhui.common.utils.R;
import com.wfuhui.modules.book.entity.BookEntity;
import com.wfuhui.modules.book.service.BookService;

/**
 * 小说接口
 * @author lzl
 *
 */
@RestController
@RequestMapping("/api/book")
public class ApiBookController {
	
	@Autowired
	private BookService bookService;
	
	/**
	 * 查询列表
	 * @param map
	 * @return
	 */
	@AuthIgnore
	@GetMapping("list")
    public R list(@RequestParam Map<String, Object> map){
		Query query = new Query(map);
    	List<BookEntity> bookList = bookService.queryList(query);
    	Integer total = bookService.queryTotal(map);
        return R.ok().put("bookList", bookList).put("total", total);
    }
    
	/**
	 * 详情
	 * @param id
	 * @return
	 */
	@AuthIgnore
    @GetMapping("detail")
    public R detail(int id){
    	BookEntity book = bookService.queryObject(id);
    	return R.ok().put("book", book);
    }
	
	/**
	 * 收藏最多
	 * @return
	 */
	@AuthIgnore
	@GetMapping("listHistory")
    public R listHistory(){
		List<BookEntity> bookList = bookService.queryListHistory();
		return R.ok().put("bookList", bookList);
	}
	
	/**
	 * 评论最多
	 * @return
	 */
	@AuthIgnore
	@GetMapping("listEvaluate")
	public R listEvaluate(){
		List<BookEntity> bookList = bookService.queryListEvaluate();
		return R.ok().put("bookList", bookList);
	}
    
}
