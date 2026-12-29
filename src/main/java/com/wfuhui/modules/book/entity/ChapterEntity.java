package com.wfuhui.modules.book.entity;

import java.io.Serializable;
import java.util.Date;



/**
 * 章节
 * 
 * @author lizhengle
 * @email 
 */
public class ChapterEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	
	//
	private Integer id;
	//标题
	private String title;
	//内容
	private String content;
	//小说id
	private Integer bookId;
	//创建时间
	private Date createTime;
	
	private BookEntity book;
	
	private Integer sort;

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
	 * 设置：标题
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
	 * 获取：标题
	 */
	public String getTitle() {
		return title;
	}
	/**
	 * 设置：内容
	 */
	public void setContent(String content) {
		this.content = content;
	}
	/**
	 * 获取：内容
	 */
	public String getContent() {
		return content;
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
	
	public Integer getSort() {
		return sort;
	}
	
	public void setSort(Integer sort) {
		this.sort = sort;
	}
	
}
