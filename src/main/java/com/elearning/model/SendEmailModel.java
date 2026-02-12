package com.elearning.model;

import org.springframework.web.multipart.MultipartFile;

public class SendEmailModel {
	 private String[] toAddress;
	 private String subject;
	 private String content;
	 private MultipartFile file;
	 private String[] cc;
	 private boolean isHtmlMsg;
	 
	 public SendEmailModel()
	    {
	     super();
	    }
	public String[] getToAddress() {
		return toAddress;
	}
	public void setToAddress(String[] toAddress) {
		this.toAddress = toAddress;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	
	public MultipartFile getFile() {
		return file;
	}
	public void setFile(MultipartFile file) {
		this.file = file;
	}
	public String[] getCc() {
		return cc;
	}
	public void setCc(String[] cc) {
		this.cc = cc;
	}
	public boolean isHtmlMsg() {
		return isHtmlMsg;
	}
	public void setHtmlMsg(boolean isHtmlMsg) {
		this.isHtmlMsg = isHtmlMsg;
	}
	 
	 
}
