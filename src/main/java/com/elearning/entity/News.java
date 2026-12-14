package com.elearning.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

/**
 * The persistent class for the NEWS database table.
 * 
 */
@Entity
@Table(name="NEWS")
@NamedQuery(name="News.findAll", query="SELECT n FROM News n")
public class News implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="BY_LINE")
	private String byLine;

	private String category;

	
	@Column(name="DATES")
	private String date;

	@Column(name="HEAD_LINE")
	private String headLine;

	private String image;

	@Lob
	private String summary;
	
	@Column(name="VIEWS")
	private int view;

	public News() {
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getByLine() {
		return this.byLine;
	}

	public void setByLine(String byLine) {
		this.byLine = byLine;
	}

	public String getCategory() {
		return this.category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDate() {
		return this.date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getHeadLine() {
		return this.headLine;
	}

	public void setHeadLine(String headLine) {
		this.headLine = headLine;
	}

	public String getImage() {
		return this.image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getSummary() {
		return this.summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public int getView() {
		return this.view;
	}

	public void setView(int view) {
		this.view = view;
	}

}