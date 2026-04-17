package org.example.project_base_spring_mvc.controller;

import org.example.project_base_spring_mvc.Model.TaskItem;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class TaskController {

    private List<TaskItem> tasks = new ArrayList<>();

    public TaskController() {
        tasks.add(new TaskItem("T1", "Học Spring MVC", LocalDate.now().plusDays(3), "HIGH"));
        tasks.add(new TaskItem("T2", "Làm báo cáo", LocalDate.now().plusDays(5), "MEDIUM"));
    }

    @GetMapping("/tasks")
    public String showTasks(Model model) {
        model.addAttribute("tasks", tasks);
        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    @PostMapping("/tasks")
    public String addTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem,
                          BindingResult result) {
        if (result.hasErrors()) {
            return "task-form";
        }
        tasks.add(taskItem);
        return "redirect:/tasks";
    }
}
