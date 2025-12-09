package com.controller;

import java.io.IOException;

import com.model.TaskModel;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/todo")
public class TaskController extends HttpServlet {

    private TaskModel model = new TaskModel();

    public void doPost(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("add".equals(action)) {
            String task = req.getParameter("task");
            model.addTask(task);
        }
        else if("update".equals(action)) {
            int index = Integer.parseInt(req.getParameter("index"));
            String newValue = req.getParameter("task");
            model.updateTask(index, newValue);
        }


        req.setAttribute("tasks", model.getTasks());
        RequestDispatcher rd = req.getRequestDispatcher("/add.jsp");
        rd.forward(req, res);
    }

  
    public void doGet(HttpServletRequest req, HttpServletResponse res) 
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            int index = Integer.parseInt(req.getParameter("index"));
            String deletedTask =   model.deleteTask(index);
          
            
            HttpSession session = req.getSession();
            session.setAttribute("lastDeletedTask", deletedTask);
            session.setAttribute("lastDeletedIndex", index);
        }
        
        if ("undo".equals(action)) {
            HttpSession session = req.getSession();
            String lastDeletedTask = (String) session.getAttribute("lastDeletedTask");
            Integer lastDeletedIndex = (Integer) session.getAttribute("lastDeletedIndex");

            if (lastDeletedTask != null && lastDeletedIndex != null) {
                model.getTasks().add(lastDeletedIndex, lastDeletedTask);
                // Clear session attributes after undo
                session.removeAttribute("lastDeletedTask");
                session.removeAttribute("lastDeletedIndex");
            }
        }


        req.setAttribute("tasks", model.getTasks());
        RequestDispatcher rd = req.getRequestDispatcher("/add.jsp");
        rd.forward(req, res);
    }
    
   
}
