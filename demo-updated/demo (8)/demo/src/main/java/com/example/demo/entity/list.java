package com.example.demo.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class list {
	@Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate date;
	private String Task;
	private Boolean completed;
	public list(Integer id, LocalDate date, String task, Boolean completed) {
		super();
		this.id = id;
		this.date = date;
		Task = task;
		this.completed = completed;
	}
	public list() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "list [id=" + id + ", date=" + date + ", Task=" + Task + ", completed=" + completed + "]";
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getTask() {
		return Task;
	}
	public void setTask(String task) {
		Task = task;
	}
	public Boolean getCompleted() {
		return completed;
	}
	public void setCompleted(Boolean completed) {
		this.completed = completed;
	}
	

}
