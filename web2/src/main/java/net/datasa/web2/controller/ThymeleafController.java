package net.datasa.web2.controller;

import lombok.extern.slf4j.Slf4j;
import net.datasa.web2.dto.Person;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 타임리프 테스트
 */
@RequestMapping("th")
@Slf4j
@Controller
public class ThymeleafController {

    @GetMapping("/thymeleaf1")
    public String th1(Model model) {
        String a = "문자열";
        int b = 123;
        Person c = new Person("aaa", "111", "김철수", "010-1111-2222");
        String d = "<h1>HTML태그</h1>";
        String e = "https://www.google.com";

        model.addAttribute("str", a);
        model.addAttribute("number", b);
        model.addAttribute("person", c);
        model.addAttribute("tag", d);
        model.addAttribute("url", e);

        return "thView/th1";
    }

    @GetMapping("/thymeleaf2")
    public String th2() {


        return "thView/th2";
    }
}
