package com.zhouwenjie.gittest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RebaseDemoController {

    @GetMapping("/rebase-demo")
    public String rebaseDemo() {
        return "rebased feature";
    }
}
