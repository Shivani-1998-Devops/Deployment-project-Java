package com.todo.controller;


import com.todo.model.Todo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class TodoController {

    private List<Todo> todoList = new ArrayList<>();

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("todos", todoList);

        return "index";
    }

    @PostMapping("/add")
    public String addTodo(@RequestParam String task) {

        todoList.add(new Todo(task));

        return "redirect:/";
    }
}