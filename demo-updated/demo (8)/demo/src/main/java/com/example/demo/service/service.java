package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.list;

public interface service {
	public list addtask(String s);
	public String donetask(Integer id);
	public List<list> CompletedTask();
	public List<list> NotCompletedtask();
	public List<list> progress();
	public String  deletetask(Integer id);
	public String updatetask(Integer id,String s);
	
	

}
