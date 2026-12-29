package com.wfuhui.modules.book.api;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wfuhui.common.annotation.AuthIgnore;
import com.wfuhui.common.utils.Query;
import com.wfuhui.common.utils.R;
import com.wfuhui.modules.book.entity.HistoryEntity;
import com.wfuhui.modules.book.service.HistoryService;

/**
 * 阅读历史接口
 * @author lzl
 */
@RestController
@RequestMapping("/api/history")
public class ApiHistoryController {
	
	@Autowired
	private HistoryService historyService;
	
	/**
	 * 查询列表
	 * @param map
	 * @return
	 */
	@GetMapping("list")
    public R list(@RequestParam Map<String, Object> map, @RequestAttribute("userId") Integer userId){
		map.put("memberId", userId);
		Query query = new Query(map);
    	List<HistoryEntity> historyList = historyService.queryList(query);
    	Integer total = historyService.queryTotal(map);
        return R.ok().put("historyList", historyList).put("total", total);
    }
    
	/**
	 * 保存
	 * @param history
	 * @param userId
	 * @return
	 */
	@RequestMapping("/save")
	public R save(Integer bookId, @RequestAttribute("userId") Integer userId){
		HistoryEntity history = new HistoryEntity();
		history.setBookId(bookId);
		history.setMemberId(userId);
		history.setCreateTime(new Date());
		historyService.save(history);
		
		return R.ok();
	}
	
	@RequestMapping("/delete")
	public R delete(Integer id){
		historyService.delete(id);
		
		return R.ok();
	}
    
}
