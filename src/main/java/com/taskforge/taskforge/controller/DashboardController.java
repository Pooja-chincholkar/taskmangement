package com.taskforge.taskforge.controller;

import com.taskforge.taskforge.model.Task;
import com.taskforge.taskforge.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {

    @Autowired
    private TaskRepository taskRepository;

    
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("task", new Task());
        return "dashboard";
    }

    
    @PostMapping("/save")
    public String saveTask(@ModelAttribute Task task) {

        // If status empty → make Pending default
        if (task.getStatus() == null || task.getStatus().isEmpty()) {
            task.setStatus("Pending");
        }

        taskRepository.save(task);
        return "redirect:/dashboard";
    }

    
    @GetMapping("/edit/{id}")
    public String editTask(@PathVariable Long id, Model model) {
        Task task = taskRepository.findById(id).orElse(null);
        model.addAttribute("task", task);
        model.addAttribute("tasks", taskRepository.findAll());
        return "dashboard";
    }

  
    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return "redirect:/dashboard";
    }
}