package com.elearning.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elearning.dao.NewsDao;
import com.elearning.entity.News;

@Service
public class NewsService {
	@Autowired
	private NewsDao newsDao;

	public News addNews(News news) {
		return newsDao.save(news);
	}

	public List<News> getNews() {
		// TODO Auto-generated method stub
		return newsDao.findAllNews();
	}

	public void DeleteNews(Long id) {
		// TODO Auto-generated method stub
		newsDao.deleteById(id);
	}

	public News updateNews(News news) {
		return newsDao.save(news);
	}

	public News getNewsById(Long id) {
		return newsDao.findById(id).orElse(null);
	}

	public List<News> getByCategory(String news) {
		// TODO Auto-generated method stub
		return newsDao.findByCategory(news);
	}

	public List<News> searchNewsByKeyword(String searchKey) {
		// TODO Auto-generated method stub
		return newsDao.searchNewsByKeyword(searchKey);

	}

	public List<News> getMostReadNews() {
		// TODO Auto-generated method stub
		return newsDao.getMostReadNews();

	}

	public News updateView(Long id) {
		// TODO Auto-generated method stub
		News obj = newsDao.findById(id).orElse(null);
		if (obj != null) {
			int noOfView = obj.getView();
			noOfView++;
			obj.setView(noOfView);
		}
		return newsDao.save(obj);
	}

}
