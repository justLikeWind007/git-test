package com.zhouwenjie.gittest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    @GetMapping("/tasks")
    public List<String> tasks() {
        return List.of("learn git merge", "practice rebase", "review squash merge");
    }
}
