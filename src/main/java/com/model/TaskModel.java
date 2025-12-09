package com.model;

import java.util.ArrayList;
import java.util.List;

public class TaskModel {

	List<String> tasks=new ArrayList<>();
	  String lastDeletedTask = null;
	  int lastDeletedIndex = -1;
	 

	public void addTask(String task) {
		if(task!=null && !task.trim().isEmpty()) {
			tasks.add(task);
		}
	}
	
	public String deleteTask(int index) {
	    if (index >= 0 && index < tasks.size()) {
	        return tasks.remove(index); 
	    }
	    return null;
	}
	
	public void updateTask(int index, String newValue) {
	    if (index >= 0 && index < tasks.size()) {
	        tasks.set(index, newValue);
	    }
	}
	public List<String> getTasks() {
	    return tasks;
	}
	
	


}
