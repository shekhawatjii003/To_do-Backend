package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.list;
import com.example.demo.service.implementation;

@RestController
public class controller {
	@Autowired
	private implementation impl;
	
	@GetMapping("/addtask/{s}")
	public ResponseEntity<list> addtask(@PathVariable("s" )String s){
		list response=impl.addtask(s);
		return new ResponseEntity<list>(response,HttpStatus.CREATED);
	}
	
	@PostMapping("/donetask/{id}")
	public ResponseEntity<String> donetask(@PathVariable("id") Integer id){
		String response=impl.donetask(id);
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}
	@GetMapping("/completedtask")
	public ResponseEntity<List<list>> completedtask(){
		List<list> response=impl.CompletedTask();
		return new ResponseEntity<List<list>>(response,HttpStatus.OK);
	}
	@GetMapping("/NotCompletedTask")
	public ResponseEntity<List<list>> NotCompletedTask(){
		List<list> response=impl.NotCompletedtask();
		return new ResponseEntity<List<list>>(response,HttpStatus.OK);
	}
	@GetMapping("/progress")
	public ResponseEntity<List<list>>progress(){
		List<list>response=impl.progress();
		return new ResponseEntity<List<list>>(response,HttpStatus.OK);
	}
	@PostMapping("/deletetask/{id}")
	public ResponseEntity<String> deletetask(@PathVariable("id") Integer id){
		String response=impl.deletetask(id);
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}
	@PostMapping("/updatetask/{id}/{s}")
	public ResponseEntity<String>updatetask(@PathVariable("id") Integer id,@PathVariable("s") String s){
		String response=impl.updatetask(id, s);
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}

}
