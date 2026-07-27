package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.list;
import com.example.demo.repo.repository;

@Service
public class implementation implements service {
	@Autowired
	private repository repo;

	@Override
    public list addtask(String s) {

        list lis = new list();   // Create object

        lis.setTask(s);
        lis.setCompleted(false);

        return repo.save(lis);   // Save to database and return the saved row (with generated id + date)
    }

	@Override
	public String donetask(Integer id) {

	    Optional<list> optional = repo.findById(id);

	    if (optional.isPresent()) {

	        list l = optional.get();
	        l.setCompleted(true);

	        repo.save(l);

	       return"Successfully Completed The Task " + id;

	    } else {
	        throw new RuntimeException("Task not found with id: " + id);
	    }
	}

	@Override
	public List<list> CompletedTask() {
		// TODO Auto-generated method stub
		return repo.findCompleted();
	}

	@Override
	public List<list> NotCompletedtask() {
		// TODO Auto-generated method stub
		return repo.findPending();
	}

	@Override
	public List<list> progress() {
		// TODO Auto-generated method stub
		return repo.getTodayTasks();
	}

	@Override
	public String deletetask(Integer id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		return "Successfully Deleted";
	}

	@Override
	public String updatetask(Integer id, String s) {
		// TODO Auto-generated method stub
		Optional<list>optional=repo.findById(id);
		if(optional.isPresent()) {
			 list l = optional.get();
		        l.setTask(s);

		        repo.save(l);

		       return"Successfully Updated The Task " + id;
			
		}
		else {
			throw new RuntimeException("Task not found with id: " + id);
			
		}
	}

}
