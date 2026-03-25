package com.cms.model;

public class Complaint {
	private int id;
	private String name;
	private String issue;
	private String status;

	public Complaint() {
	}

	public Complaint(String name, String issue, String status) {
		this.name = name;
		this.issue = issue;
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getIssue() {
		return issue;
	}

	public void setIssue(String issue) {
		this.issue = issue;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
