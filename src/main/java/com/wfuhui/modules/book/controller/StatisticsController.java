package com.wfuhui.modules.book.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wfuhui.common.utils.DateUtils;
import com.wfuhui.common.utils.R;
import com.wfuhui.modules.book.service.BookService;
import com.wfuhui.modules.book.service.HistoryService;
import com.wfuhui.modules.member.service.MemberService;




/**
 * 分类
 * 
 * @author lizhengle
 * @email 
 */
@RestController
@RequestMapping("statistics")
public class StatisticsController {
	@Autowired
	private MemberService userService;
	@Autowired
	private BookService bookService;
	@Autowired
	private HistoryService historyService;
	
	/**
	 * 
	 */
	@RequestMapping("/query")
	public R query(@RequestParam Map<String, Object> params){
		Integer memberTotal = userService.queryTotal(params);
		Integer bookTotal = bookService.queryTotal(params);
		Integer historyTotal = historyService.queryTotal(params);
		
		Map<String, Object> result = new HashMap<String, Object>();
		result.put("memberTotal", memberTotal);
		result.put("bookTotal", bookTotal);
		result.put("historyTotal", historyTotal);
		
		// 近7天订单数
		List<Map<String, String>> historyCountList = historyService.queryHistoryCount();
		List<Map<String, String>> newHistoryCountList = new ArrayList<>();
		if (historyCountList == null || historyCountList.size() < 7) {
			for (int i = -7; i < 0; i++) {
				// 补齐近7天数据，值为0
				Date now = new Date();
				Map<String, String> c = hasDate(DateUtils.format(DateUtils.add(now, i)), historyCountList);
				if(c == null) {
					Map<String, String> m = new HashMap<>();
					m.put("createTime", DateUtils.format(DateUtils.add(now, i)));
					m.put("count", "0");
					newHistoryCountList.add(m);
				}else {
					newHistoryCountList.add(c);
				}
			}
			result.put("historyCountList", newHistoryCountList);
		}else {
			result.put("historyCountList", historyCountList);
		}
		return R.ok().put("statistics", result);
		
	}
	
	private Map<String, String> hasDate(String date, List<Map<String, String>> list) {
		for (Map<String, String> map : list) {
			if(date.equals(map.get("createTime"))) {
				return map;
			}
		}
		return null;
	}
}
