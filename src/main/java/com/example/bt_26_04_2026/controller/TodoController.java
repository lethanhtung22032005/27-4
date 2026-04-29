package com.example.bt_26_04_2026.controller;

import com.example.bt_26_04_2026.model.Todo;
import com.example.bt_26_04_2026.repository.TodoRepository;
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

    // ========== READ: Hiển thị danh sách ==========
    @GetMapping
    public String index(Model model) {
        List<Todo> todos = todoRepository.findAll();
        model.addAttribute("todos", todos);
        model.addAttribute("todo", new Todo()); // cho form thêm mới
        return "index";
    }

    // ========== CREATE: Hiển thị form thêm mới ==========
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "form";
    }

    // ========== CREATE: Xử lý submit thêm mới ==========
    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("todo") Todo todo,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            return "form"; // có lỗi → trả về form, hiển thị lỗi
        }
        todoRepository.save(todo);
        return "redirect:/todos";
    }


    // ========== UPDATE: Hiển thị form với dữ liệu cũ ==========
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        // findById trả về Optional → xử lý trường hợp không tìm thấy
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Todo với id: " + id));

        model.addAttribute("todo", todo);
        return "form"; // tái sử dụng form của Ngày 1
    }

    // ========== UPDATE: Xử lý submit cập nhật ==========
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("todo") Todo todo,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "form"; // có lỗi Validation → trả về form
        }

        todo.setId(id); // đảm bảo ID đúng (dù đã có hidden field)
        todoRepository.save(todo); // Hibernate tự UPDATE vì ID đã tồn tại

        // Flash Attribute — thông báo tồn tại sau 1 lần redirect
        redirectAttributes.addFlashAttribute("message", "✅ Cập nhật task thành công!");
        return "redirect:/todos";
    }

    // ========== DELETE: Xóa theo ID ==========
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
}
