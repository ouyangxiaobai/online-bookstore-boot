package com.wfuhui.modules.book.api;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wfuhui.common.annotation.AuthIgnore;
import com.wfuhui.common.utils.R;
import com.wfuhui.modules.book.entity.EvaluationEntity;
import com.wfuhui.modules.book.service.EvaluationService;

/**
 * 评价留言
 * @author lzl
 *
 */
@RestController
@RequestMapping("/api/evaluation")
public class ApiEvaluationController {
	
	@Autowired
	private EvaluationService evaluationService;
	
	@AuthIgnore
    @GetMapping("list")
	public R list(@RequestParam Map<String, Object> map) {
		List<EvaluationEntity> evaluations = evaluationService.queryList(map);
		return R.ok().put("evaluations", evaluations);
	}
	
	@PostMapping("save")
	public R save(@RequestAttribute("userId") Long userId, @RequestBody EvaluationEntity orderEvaluation) {
		orderEvaluation.setCreateTime(new Date());
		orderEvaluation.setMemberId(userId);
		evaluationService.save(orderEvaluation);
		return R.ok();
	}
}
