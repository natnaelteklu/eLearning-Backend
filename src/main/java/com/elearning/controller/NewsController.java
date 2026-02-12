package com.elearning.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.elearning.entity.News;
import com.elearning.service.NewsService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.bytebuddy.utility.RandomString;

@RestController
@CrossOrigin()
public class NewsController {

	@Value("${app.upload-path}")
	public String uploadCourse;
	
	@Autowired
	private NewsService newsService;

	@PostMapping("/addNews")
	@PreAuthorize("hasRole('ADMIN')")
	public News addNews(@RequestParam(name = "newsForm") String news,
			@RequestParam(name = "newsTumbnail") MultipartFile thumbnail)
			throws JsonMappingException, JsonProcessingException {
		News data = new ObjectMapper().readValue(news, News.class);
		StringBuilder fileNames = new StringBuilder();
		String extension = FilenameUtils.getExtension(thumbnail.getOriginalFilename());
		String filename = data.getHeadLine() + RandomString.make(5) + "." + extension;
		Path FileNameAndPath = Paths.get(uploadCourse+"/NewsImage", filename);

		try {

			Files.write(FileNameAndPath, thumbnail.getBytes());
		} catch (IOException e) {
			e.printStackTrace();
		}
		data.setImage(filename);
		return newsService.addNews(data);
	}

	@GetMapping("/getNews")
	public List<News> getNews() {
		return newsService.getNews();
	}
	
	@GetMapping("/getNewsByCategory/{category}")
	public List<News> getByCategory(@PathVariable String category) {
		return newsService.getByCategory(category);
	}

	@GetMapping("/getNewsById/{id}")
	public News getNewsById(@PathVariable Long id) {
		return newsService.getNewsById(id);
	}

	@PutMapping("/updateNewsById/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public News updateNews(@RequestParam(name = "newsForm") String news,
			@RequestParam(name = "newsTumbnail") MultipartFile thumbnail, @PathVariable(name = "id") Long id)
			throws JsonMappingException, JsonProcessingException {
		News data = new ObjectMapper().readValue(news, News.class);
		News existingNews = newsService.getNewsById(id);
		if (existingNews != null) {
			
			String extension = FilenameUtils.getExtension(thumbnail.getOriginalFilename());
			String filename = data.getHeadLine() + RandomString.make(5) + "." + extension;
			Path FileNameAndPath = Paths.get(uploadCourse+"/NewsImage", filename);
			try {

				Files.write(FileNameAndPath, thumbnail.getBytes());
			} catch (IOException e) {
				e.printStackTrace();
			}
			existingNews.setImage(filename);
			existingNews.setHeadLine(data.getHeadLine());
			existingNews.setByLine(data.getByLine());
			existingNews.setCategory(data.getCategory());
			existingNews.setSummary(data.getSummary());

			return newsService.updateNews(existingNews);
		}
		return null;
	}

	@DeleteMapping("/deleteNews/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public void deleteNews(@PathVariable Long id) {
		newsService.DeleteNews(id);
	}

	@GetMapping({ "/searchNewsByKeyword/{searchKey}" })
	public List<News> searchNewsByKeyword(@PathVariable("searchKey") String searchKey) {
		return newsService.searchNewsByKeyword(searchKey);
	}

	@GetMapping("/getMostReadNews")
	List<News> getMostReadNews() {
		try {
			return newsService.getMostReadNews();
		} catch (Exception ex) {
			ex.printStackTrace();
		}

		return null;
	}
	
	@GetMapping("/updateView/{id}")
	public News updateView(@PathVariable Long id) {
		return newsService.updateView(id);
	}

}
