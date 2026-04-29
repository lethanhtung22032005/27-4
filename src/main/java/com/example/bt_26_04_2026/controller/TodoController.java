package com.example.bt_26_04_2026.controller;

import com.example.bt_26_04_2026.model.Todo;
import com.example.bt_26_04_2026.repository.TodoRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/todos")
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping
    public String index(Model model) {
        List<Todo> todos = todoRepository.findAll();
        model.addAttribute("todos", todos);
        model.addAttribute("todo", new Todo());
        return "index";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("todo") Todo todo,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            return "form";
        }
        todoRepository.save(todo);
        return "redirect:/todos";
    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Todo với id: " + id));

        model.addAttribute("todo", todo);
        return "form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("todo") Todo todo,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "form";
        }

        todo.setId(id);
        todoRepository.save(todo);

        redirectAttributes.addFlashAttribute("message", "✅ Cập nhật task thành công!");
        return "redirect:/todos";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         RedirectAttributes redirectAttributes) {
        try {
            todoRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "🗑️ Xóa task thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("message", "❌ Không tìm thấy task để xóa!");
        }
        return "redirect:/todos";
    }

    @GetMapping
    public String index(Model model, HttpSession session) {

        String ownerName = (String) session.getAttribute("ownerName");

        if (ownerName == null) {
            return "redirect:/welcome";
        }

        model.addAttribute("ownerName", ownerName);

        List<Todo> todos = todoRepository.findAll();
        model.addAttribute("todos", todos);
        model.addAttribute("todo", new Todo());

        return "index";
    }
}
