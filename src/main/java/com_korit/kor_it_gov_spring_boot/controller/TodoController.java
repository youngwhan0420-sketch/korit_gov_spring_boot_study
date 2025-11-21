//package com_korit.kor_it_gov_spring_boot.controller;
//
//
//import ch.qos.logback.core.model.Model;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//
//import java.util.ArrayList;
//import java.util.List;
//
////4.
//
//@Controller
//public class TodoController {
//    private List<UserDto> users = new ArrayList<>();
//
//    @GetMapping("/todo")
//    public String addTodo() {
//        return "todo.";}  // 1. 여기까지 하고 템플릿 todo템플릿하나 만든다.
//
//    @PostMapping("/profile")
//    // 3. 이거 만들고  투두 클래스 만든다.
//        //5. 다시 여기로 온다. 이제 투두리절트하남 만드다.
//    }
//
//
//}
package com_korit.kor_it_gov_spring_boot.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
class Todo{
    private int todoId;
    private String title;
    private String content;
}

@Controller
public class TodoController {
    List<Todo> todoList = new ArrayList<>();

    @GetMapping("/todo")
    public String todo() {
        return "todo";
    }

    @PostMapping("/todo")
    public String addTodo(@RequestParam String title, @RequestParam String content, Model model) {
        Todo todo = new Todo(todoList.size() + 1, title, content);
        todoList.add(todo);
        model.addAttribute("message", title + "가 등록되었습니다.");
        return "todo-result";
    }

    @GetMapping("/todos")
    public String todos(Model model) {
        model.addAttribute("todos", todoList);
        return "todos";
    }
}