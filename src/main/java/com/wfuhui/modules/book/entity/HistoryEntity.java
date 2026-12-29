package com.wfuhui.modules.book.entity;

import java.io.Serializable;
import java.util.Date;



/**
 * 阅读历史
 * 
 * @author lizhengle
 * @email 
 */
public class HistoryEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	
	//
	private Integer id;
	//小说id
	private Integer bookId;
	//会员id
	private Integer memberId;
	//创建时间
	private Date createTime;
	
	private BookEntity book;

	/**
	 * 设置：
	 */
	public void setId(Integer id) {
		this.id = id;
	}
	/**
	 * 获取：
	 */
	public Integer getId() {
		return id;
	}
	/**
	 * 设置：小说id
	 */
	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}
	/**
	 * 获取：小说id
	 */
	public Integer getBookId() {
		return bookId;
	}
	/**
	 * 设置：会员id
	 */
	public void setMemberId(Integer memberId) {
		this.memberId = memberId;
	}
	/**
	 * 获取：会员id
	 */
	public Integer getMemberId() {
		return memberId;
	}
	/**
	 * 设置：创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}
	/**
	 * 获取：创建时间
	 */
	public Date getCreateTime() {
		return createTime;
	}
	
	public BookEntity getBook() {
		return book;
	}
	
	public void setBook(BookEntity book) {
		this.book = book;
	}
	
}
