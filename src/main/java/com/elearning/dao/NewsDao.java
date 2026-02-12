package com.elearning.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.elearning.entity.News;

public interface NewsDao extends JpaRepository<News, Long> {

	@Query(value = "SELECT * FROM news WHERE category=?1", nativeQuery = true)
	List<News> findByCategory(String news);

	@Query(value = "SELECT * FROM news order by dates DESC", nativeQuery = true)
	List<News> findAllNews();

	@Query(value = "SELECT * FROM news WHERE by_line LIKE %?1% OR dates LIKE %?1% OR head_line LIKE %?1%", nativeQuery = true)
	List<News> searchNewsByKeyword(String searchKey);

	@Query(value = "select * from news order by views DESC", nativeQuery = true)
	List<News> getMostReadNews();
}
